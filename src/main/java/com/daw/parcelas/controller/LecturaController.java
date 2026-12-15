package com.daw.parcelas.controller;

import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.service.LecturaService;
import com.daw.parcelas.service.SensorService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;

@Controller
@RequestMapping("/lecturas")
public class LecturaController {

    private final LecturaService lecturaService;
    private final SensorService sensorService;

    public LecturaController(LecturaService lecturaService, SensorService sensorService) {
        this.lecturaService = lecturaService;
        this.sensorService = sensorService;
    }

    @GetMapping
    public String listar(@RequestParam(required = false) Long sensorId,
                         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate desde,
                         @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate hasta,
                         @PageableDefault(size = 20, sort = "fechaHora", direction = Sort.Direction.DESC) Pageable pageable,
                         Model model) {

        if (desde != null && hasta != null && desde.isAfter(hasta)) {
            model.addAttribute("error", "La fecha «Desde» no puede ser posterior a «Hasta».");
        }

        Page<Lectura> pagina = lecturaService.buscar(sensorId, desde, hasta, pageable);

        model.addAttribute("pagina", pagina);
        model.addAttribute("sensores", sensorService.listarTodos());
        model.addAttribute("sensorIdSel", sensorId);
        model.addAttribute("desde", desde);
        model.addAttribute("hasta", hasta);

        return "lecturas/lista";
    }
}