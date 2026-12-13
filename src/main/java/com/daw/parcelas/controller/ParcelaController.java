package com.daw.parcelas.controller;
import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import com.daw.parcelas.service.ParcelaService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;


@Controller
@RequestMapping("/parcelas")
public class ParcelaController {

    private final ParcelaService parcelaService;

    public ParcelaController(ParcelaService parcelaService) {
        this.parcelaService = parcelaService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("parcelas", parcelaService.listarTodas());
        model.addAttribute("superficieTotal", parcelaService.superficieTotal());
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("parcela", parcelaService.buscarPorId(id));
        return "parcelas/detalle";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("parcela", new Parcela());
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/formulario";
    }

    @PostMapping
    public String guardar(@Valid @ModelAttribute Parcela parcela, BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("tipos", TipoCultivo.values());
            return "parcelas/formulario";
        }

        parcelaService.guardar(parcela);
        redirectAttributes.addFlashAttribute("exito", "Parcela guardada correctamente");
        return "redirect:/parcelas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id) {
        parcelaService.eliminar(id);
        return "redirect:/parcelas";
    }

    @GetMapping("/cultivo/{tipo}")
    public String listarPorCultivo(@PathVariable TipoCultivo tipo, Model model) {
        model.addAttribute("parcelas", parcelaService.buscarPorTipoCultivo(tipo));
        model.addAttribute("superficieTotal", parcelaService.superficieTotal());
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/lista";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("parcela", parcelaService.buscarPorId(id));
        model.addAttribute("tipos", TipoCultivo.values());
        return "parcelas/formulario";
    }

    @GetMapping("/buscar")
    public String buscarAsinc(@RequestParam(required = false) String q,
                              @RequestParam(required = false) TipoCultivo cultivo,
                              Model model) {
        model.addAttribute("parcelas", parcelaService.buscar(q, cultivo));
        model.addAttribute("q", q);
        model.addAttribute("cultivoSel", cultivo);
        return "parcelas/lista :: tablaParcelas";
    }
}
