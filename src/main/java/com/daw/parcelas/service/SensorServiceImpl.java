package com.daw.parcelas.service;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import com.daw.parcelas.repository.LecturaRepository;
import com.daw.parcelas.repository.SensorRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Locale;

@Service
@Transactional(readOnly = true)
public class SensorServiceImpl implements SensorService {

    private final SensorRepository sensorRepository;
    private final LecturaRepository lecturaRepository;

    public SensorServiceImpl(SensorRepository sensorRepository, LecturaRepository lecturaRepository) {
        this.sensorRepository = sensorRepository;
        this.lecturaRepository = lecturaRepository;
    }

    @Override
    public List<Sensor> listarTodos() {
        return sensorRepository.findAllByOrderByCodigoAsc();
    }

    @Override
    public List<Sensor> listarPorParcela(Long parcelaId) {
        return sensorRepository.findByParcelaIdOrderByCodigoAsc(parcelaId);
    }

    @Override
    public Sensor buscarPorId(Long id) {
        return sensorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No existe el sensor con id " + id));
    }

    @Override
    @Transactional
    public Sensor guardar(Sensor sensor) {
        if (sensor.getCodigo() != null) {
            sensor.setCodigo(sensor.getCodigo().trim().toUpperCase(Locale.ROOT));
        }
        return sensorRepository.save(sensor);
    }

    @Override
    @Transactional
    public int eliminar(Long id) {
        Sensor sensor = buscarPorId(id);
        int borradas = lecturaRepository.borrarPorSensor(id);
        sensorRepository.delete(sensor);
        return borradas;
    }

    @Override
    public long contar() {
        return sensorRepository.count();
    }

    @Override
    public boolean codigoEnUso(String codigo, Long idActual) {
        if (codigo == null || codigo.isBlank()) {
            return false;
        }
        return sensorRepository.findByCodigoIgnoreCase(codigo.trim())
                .map(s -> idActual == null || !s.getId().equals(idActual))
                .orElse(false);
    }

    @Override
    public List<Sensor> buscar(Long parcelaId, TipoSensor tipo) {
        return sensorRepository.buscar(parcelaId, tipo);
    }
}