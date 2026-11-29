package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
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
    public Producto[] getProductos() {
        return Producto.values();
    }

    @ModelAttribute("calidades")
    public Calidad[] getCalidades() {
        return Calidad.values();
    }

    @GetMapping
    public String getAllProducciones(@RequestParam(required = false) Producto producto,
                                     @RequestParam(required = false) Calidad calidad,
                                     Model model) {
        var producciones = produccionService.buscar(producto, calidad);
        model.addAttribute("producciones", producciones);
        model.addAttribute("productoSel", producto);
        model.addAttribute("calidadSel", calidad);
        return "producciones/lista";
    }

    @GetMapping("/{id}")
    public String getProduccionById(@PathVariable Long id, Model model) {
        var produccion = produccionService.getProduccionById(id);
        model.addAttribute("produccion", produccion);
        return "producciones/detalle";
    }

    @GetMapping("/nueva")
    public String newProduccion(Model model) {
        var produccion = new Produccion();
        produccion.setFechaRecoleccion(LocalDate.now());
        model.addAttribute("produccion", produccion);
        return "producciones/formulario";
    }

    @PostMapping
    public String saveProduccion(@Valid Produccion produccion,
                                 BindingResult errors,
                                 RedirectAttributes flash) {
        if (errors.hasErrors()) {
            return "producciones/formulario";
        }
        produccionService.saveProduccion(produccion);
        flash.addFlashAttribute("mensaje",
                "Producción de «" + produccion.getProducto().getEtiqueta() + "» registrada correctamente");
        return "redirect:/producciones";
    }

    @GetMapping("/{id}/editar")
    public String updateProduccion(@PathVariable Long id, Model model) {
        var produccion = produccionService.getProduccionById(id);
        model.addAttribute("produccion", produccion);
        return "producciones/formulario";
    }

    @PostMapping("/{id}")
    public String actualizarProduccion(@PathVariable Long id,
                                       @Valid Produccion produccion,
                                       BindingResult errors,
                                       RedirectAttributes flash) {
        produccion.setId(id);
        if (errors.hasErrors()) {
            return "producciones/formulario";
        }
        produccionService.saveProduccion(produccion);
        flash.addFlashAttribute("mensaje",
                "Producción de «" + produccion.getProducto().getEtiqueta() + "» actualizada correctamente");
        return "redirect:/producciones";
    }

    @PostMapping("/{id}/eliminar")
    public String deleteProduccion(@PathVariable Long id, RedirectAttributes flash) {
        var produccion = produccionService.getProduccionById(id);
        produccionService.deleteProduccionById(id);
        flash.addFlashAttribute("mensaje",
                "Producción de «" + produccion.getProducto().getEtiqueta() + "» eliminada correctamente");
        return "redirect:/producciones";
    }
}