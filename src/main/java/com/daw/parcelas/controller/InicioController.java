package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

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

        return "inicio";
    }

}
