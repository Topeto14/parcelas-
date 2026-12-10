package com.daw.parcelas.controller;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionService;
import com.daw.parcelas.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/parcelas")
public class ParcelaController {

    private final ParcelaService parcelaService;
    private final SensorService sensorService;
    private final ProduccionService produccionService;

    public ParcelaController(ParcelaService parcelaService,
                             SensorService sensorService,
                             ProduccionService produccionService) {
        this.parcelaService = parcelaService;
        this.sensorService = sensorService;
        this.produccionService = produccionService;
    }

    @ModelAttribute("tipos")
    public TipoCultivo[] tipos() {
        return TipoCultivo.values();
    }

    @GetMapping
    public String listar(@RequestParam(required = false) String q,
                         @RequestParam(required = false) TipoCultivo cultivo,
                         Model model) {
        cargarListado(q, cultivo, model);
        return "parcelas/lista";
    }

    @GetMapping("/buscar")
    public String buscarAsinc(@RequestParam(required = false) String q,
                              @RequestParam(required = false) TipoCultivo cultivo,
                              Model model) {
        cargarListado(q, cultivo, model);
        return "parcelas/lista :: tablaParcelas";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        List<Produccion> producciones = produccionService.listarPorParcela(id);
        double totalKg = producciones.stream()
                .mapToDouble(p -> p.getCantidadKg() != null ? p.getCantidadKg() : 0.0)
                .sum();

        model.addAttribute("parcela", parcelaService.buscarPorId(id));
        model.addAttribute("sensores", sensorService.listarPorParcela(id));
        model.addAttribute("producciones", producciones);
        model.addAttribute("totalKg", totalKg);
        return "parcelas/detalle";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("parcela", new Parcela());
        return "parcelas/formulario";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute Parcela parcela,
                          BindingResult result,
                          RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "parcelas/formulario";
        }

        parcelaService.guardar(parcela);
        redirectAttributes.addFlashAttribute("exito", "Parcela guardada correctamente");
        return "redirect:/parcelas";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("parcela", parcelaService.buscarPorId(id));
        return "parcelas/formulario";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute Parcela parcela,
                             BindingResult result,
                             RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            parcela.setId(id);
            return "parcelas/formulario";
        }

        parcela.setId(id);
        parcelaService.guardar(parcela);
        redirectAttributes.addFlashAttribute("exito", "Parcela actualizada correctamente");
        return "redirect:/parcelas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        try {
            parcelaService.eliminar(id);
            redirectAttributes.addFlashAttribute("exito", "Parcela eliminada correctamente");
        } catch (IllegalStateException ex) {
            redirectAttributes.addFlashAttribute("error", ex.getMessage());
        }
        return "redirect:/parcelas";
    }

    @GetMapping("/cultivo/{tipo}")
    public String listarPorCultivo(@PathVariable TipoCultivo tipo, Model model) {
        cargarListado(null, tipo, model);
        return "parcelas/lista";
    }

    private void cargarListado(String q, TipoCultivo cultivo, Model model) {
        List<Parcela> parcelas = parcelaService.buscar(q, cultivo);

        double superficieTotal = 0;
        for (Parcela p : parcelas) {
            if (p.getSuperficie() != null) {
                superficieTotal += p.getSuperficie();
            }
        }

        model.addAttribute("parcelas", parcelas);
        model.addAttribute("superficieTotal", superficieTotal);
        model.addAttribute("q", q);
        model.addAttribute("cultivoSel", cultivo);
    }
}