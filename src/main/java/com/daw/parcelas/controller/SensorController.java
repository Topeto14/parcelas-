package com.daw.parcelas.controller;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.service.LecturaService;
import com.daw.parcelas.service.ParcelaService;
import com.daw.parcelas.service.SensorService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/sensores")
public class SensorController {

    private final SensorService sensorService;
    private final ParcelaService parcelaService;
    private final LecturaService lecturaService;

    public SensorController(SensorService sensorService,
                            ParcelaService parcelaService,
                            LecturaService lecturaService) {
        this.sensorService = sensorService;
        this.parcelaService = parcelaService;
        this.lecturaService = lecturaService;
    }

    @ModelAttribute("tipos")
    public TipoSensor[] tipos() {
        return TipoSensor.values();
    }

    @ModelAttribute("parcelas")
    public List<Parcela> parcelas() {
        return parcelaService.listarTodas();
    }

    @GetMapping
    public String listar(@RequestParam(required = false) Long parcelaId,
                         @RequestParam(required = false) TipoSensor tipo,
                         Model model) {
        model.addAttribute("sensores", sensorService.buscar(parcelaId, tipo));
        model.addAttribute("parcelaIdSel", parcelaId);
        model.addAttribute("tipoSel", tipo);
        return "sensores/lista";
    }

    @GetMapping("/{id}")
    public String detalle(@PathVariable Long id, Model model) {
        model.addAttribute("sensor", sensorService.buscarPorId(id));
        model.addAttribute("totalLecturas", lecturaService.contarPorSensor(id));
        model.addAttribute("ultimaLectura", lecturaService.ultimaLectura(id).orElse(null));
        return "sensores/detalle";
    }

    @GetMapping("/nuevo")
    public String nuevo(@RequestParam(required = false) Long parcelaId, Model model) {
        Sensor sensor = new Sensor();
        sensor.setFechaInstalacion(LocalDate.now());
        if (parcelaId != null) {
            sensor.setParcela(parcelaService.buscarPorId(parcelaId));
        }
        model.addAttribute("sensor", sensor);
        return "sensores/formulario";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("sensor", sensorService.buscarPorId(id));
        return "sensores/formulario";
    }

    @PostMapping
    public String crear(@Valid @ModelAttribute("sensor") Sensor sensor,
                        BindingResult errores,
                        RedirectAttributes flash) {
        if (sensorService.codigoEnUso(sensor.getCodigo(), null)) {
            errores.rejectValue("codigo", "sensor.codigo.duplicado", "Ya existe un sensor con ese código");
        }
        if (errores.hasErrors()) {
            return "sensores/formulario";
        }

        sensor.setId(null);
        Sensor guardado = sensorService.guardar(sensor);

        flash.addFlashAttribute("mensaje",
                "Sensor «" + guardado.getCodigo() + "» creado correctamente");
        return "redirect:/sensores";
    }

    @PostMapping("/{id}")
    public String actualizar(@PathVariable Long id,
                             @Valid @ModelAttribute("sensor") Sensor sensor,
                             BindingResult errores,
                             RedirectAttributes flash) {
        sensorService.buscarPorId(id);
        sensor.setId(id);

        if (sensorService.codigoEnUso(sensor.getCodigo(), id)) {
            errores.rejectValue("codigo", "sensor.codigo.duplicado", "Ya existe otro sensor con ese código");
        }
        if (errores.hasErrors()) {
            return "sensores/formulario";
        }

        Sensor guardado = sensorService.guardar(sensor);

        flash.addFlashAttribute("mensaje",
                "Sensor «" + guardado.getCodigo() + "» actualizado correctamente");
        return "redirect:/sensores";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        Sensor sensor = sensorService.buscarPorId(id);
        int borradas = sensorService.eliminar(id);

        flash.addFlashAttribute("mensaje",
                "Sensor «" + sensor.getCodigo() + "» eliminado junto con " + borradas + " lectura(s)");
        return "redirect:/sensores";
    }
}