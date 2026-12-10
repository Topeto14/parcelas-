package com.daw.parcelas.controller;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.service.LecturaService;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.ProduccionService;
import com.daw.parcelas.service.SensorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    private final ParcelaService parcelaService;
    private final ProduccionService produccionService;
    private final SensorService sensorService;
    private final LecturaService lecturaService;

    public InicioController(ParcelaService parcelaService,
                            ProduccionService produccionService,
                            SensorService sensorService,
                            LecturaService lecturaService) {
        this.parcelaService = parcelaService;
        this.produccionService = produccionService;
        this.sensorService = sensorService;
        this.lecturaService = lecturaService;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalParcelas", parcelaService.contar());
        model.addAttribute("superficieTotal", parcelaService.superficieTotal());
        model.addAttribute("kilosTotales", produccionService.kilosTotales());
        model.addAttribute("partidasExtra", produccionService.contarPorCalidad(Calidad.EXTRA));
        model.addAttribute("totalSensores", sensorService.contar());
        model.addAttribute("totalLecturas", lecturaService.contar());
        model.addAttribute("ultimasProducciones", produccionService.ultimas());
        return "inicio";
    }
}