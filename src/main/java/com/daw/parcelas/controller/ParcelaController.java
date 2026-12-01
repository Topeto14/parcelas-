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

    @ModelAttribute("tipos")
    public TipoCultivo[] tipos() {
        return TipoCultivo.values();
    }

    @GetMapping
    public String listar(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) TipoCultivo cultivo,
            Model model) {

        prepararListado(q, cultivo, model);
        return "parcelas/lista";
    }

    @GetMapping("/buscar")
    public String buscar(
            @RequestParam(required = false) String q,
            @RequestParam(required = false) TipoCultivo cultivo,
            Model model) {

        prepararListado(q, cultivo, model);
        return "parcelas/lista :: tablaParcelas";
    }

    private void prepararListado(
            String q,
            TipoCultivo cultivo,
            Model model) {

        model.addAttribute("parcelas", parcelaService.buscar(q, cultivo));
        model.addAttribute("q", q);
        model.addAttribute("cultivoSel", cultivo);
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("parcela", parcelaService.buscarPorId(id));
        return "parcelas/detalle";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        model.addAttribute("parcela", new Parcela());
        return "parcelas/formulario";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("parcela", parcelaService.buscarPorId(id));
        return "parcelas/formulario";
    }

    @PostMapping
    public String crear(
            @Valid @ModelAttribute("parcela") Parcela parcela,
            BindingResult errores,
            RedirectAttributes flash) {

        parcela.setId(null);

        if (errores.hasErrors()) {
            return "parcelas/formulario";
        }

        Parcela guardada = parcelaService.guardar(parcela);

        flash.addFlashAttribute(
                "mensaje",
                "Parcela «" + guardada.getNombre() + "» creada correctamente");

        return "redirect:/parcelas";
    }

    @PostMapping("/{id}")
    public String actualizar(
            @PathVariable Long id,
            @Valid @ModelAttribute("parcela") Parcela parcela,
            BindingResult errores,
            RedirectAttributes flash) {

        parcelaService.buscarPorId(id);
        parcela.setId(id);

        if (errores.hasErrors()) {
            return "parcelas/formulario";
        }

        Parcela guardada = parcelaService.guardar(parcela);

        flash.addFlashAttribute(
                "mensaje",
                "Parcela «" + guardada.getNombre() + "» actualizada correctamente");

        return "redirect:/parcelas";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(
            @PathVariable Long id,
            RedirectAttributes flash) {

        Parcela parcela = parcelaService.buscarPorId(id);
        parcelaService.eliminar(id);

        flash.addFlashAttribute(
                "mensaje",
                "Parcela «" + parcela.getNombre() + "» eliminada correctamente");

        return "redirect:/parcelas";
    }

    @GetMapping("/cultivo/{tipo}")
    public String listarPorCultivo(@PathVariable TipoCultivo tipo) {
        return "redirect:/parcelas?cultivo=" + tipo.name();
    }
}
