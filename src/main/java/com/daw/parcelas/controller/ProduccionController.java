package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Producto;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.service.ProduccionService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/producciones")
public class ProduccionController {

    private final ProduccionService produccionService;

    public ProduccionController(ProduccionService produccionService) {
        this.produccionService = produccionService;
    }

    @ModelAttribute("productos")
    public Producto[] productos() {
        return Producto.values();
    }

    @ModelAttribute("calidades")
    public Calidad[] calidades() {
        return Calidad.values();
    }

    @GetMapping
    public String listar(
            @RequestParam(required = false) Producto producto,
            @RequestParam(required = false) Calidad calidad,
            Model model) {

        prepararListado(producto, calidad, model);
        return "producciones/lista";
    }

    @GetMapping("/buscar")
    public String buscar(
            @RequestParam(required = false) Producto producto,
            @RequestParam(required = false) Calidad calidad,
            Model model) {

        prepararListado(producto, calidad, model);
        return "producciones/lista :: tablaProducciones";
    }

    private void prepararListado(
            Producto producto,
            Calidad calidad,
            Model model) {

        model.addAttribute(
                "producciones",
                produccionService.buscar(producto, calidad));

        model.addAttribute("productoSel", producto);
        model.addAttribute("calidadSel", calidad);
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute(
                "produccion",
                produccionService.buscarPorId(id));

        return "producciones/detalle";
    }

    @GetMapping("/nueva")
    public String nueva(Model model) {
        Produccion produccion = new Produccion();
        produccion.setFechaRecoleccion(LocalDate.now());

        model.addAttribute("produccion", produccion);
        return "producciones/formulario";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute(
                "produccion",
                produccionService.buscarPorId(id));

        return "producciones/formulario";
    }

    @PostMapping
    public String crear(
            @Valid @ModelAttribute("produccion") Produccion produccion,
            BindingResult errores,
            RedirectAttributes flash) {

        produccion.setId(null);

        if (errores.hasErrors()) {
            return "producciones/formulario";
        }

        Produccion guardada = produccionService.guardar(produccion);

        flash.addFlashAttribute(
                "mensaje",
                "Producción de «" + guardada.getProducto().getEtiqueta()
                        + "» registrada correctamente");

        return "redirect:/producciones";
    }

    @PostMapping("/{id}")
    public String actualizar(
            @PathVariable Long id,
            @Valid @ModelAttribute("produccion") Produccion produccion,
            BindingResult errores,
            RedirectAttributes flash) {

        produccionService.buscarPorId(id);
        produccion.setId(id);

        if (errores.hasErrors()) {
            return "producciones/formulario";
        }

        Produccion guardada = produccionService.guardar(produccion);

        flash.addFlashAttribute(
                "mensaje",
                "Producción de «" + guardada.getProducto().getEtiqueta()
                        + "» actualizada correctamente");

        return "redirect:/producciones";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(
            @PathVariable Long id,
            RedirectAttributes flash) {

        Produccion produccion = produccionService.buscarPorId(id);
        produccionService.eliminar(id);

        flash.addFlashAttribute(
                "mensaje",
                "Producción de «" + produccion.getProducto().getEtiqueta()
                        + "» eliminada correctamente");

        return "redirect:/producciones";
    }
}