package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Producto;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.LinkedHashMap;
import java.util.Map;

@Controller
public class InicioController {

    private final ParcelaService parcelaService;
    private final ProduccionService produccionService;

    public InicioController(
            ParcelaService parcelaService,
            ProduccionService produccionService) {

        this.parcelaService = parcelaService;
        this.produccionService = produccionService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute(
                "totalParcelas",
                parcelaService.contar());

        model.addAttribute(
                "superficieTotal",
                parcelaService.superficieTotal());

        model.addAttribute(
                "kilosTotales",
                produccionService.kilosTotales());

        model.addAttribute(
                "partidasExtra",
                produccionService.contarPorCalidad(Calidad.EXTRA));

        model.addAttribute(
                "ultimasProducciones",
                produccionService.ultimas());

        Map<Producto, Double> totales = produccionService.kilosPorProducto();

        Map<String, Double> datosGrafico = new LinkedHashMap<>();

        totales.forEach((producto, kilos) ->
                datosGrafico.put(producto.getEtiqueta(), kilos));

        model.addAttribute("kilosPorProducto", datosGrafico);

        return "inicio";
    }

}
