package com.daw.parcelas.service;

import com.daw.parcelas.model.Lectura;
import com.daw.parcelas.repository.LecturaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Optional;

@Service
@Transactional(readOnly = true)
public class LecturaServiceImpl implements LecturaService {

    private final LecturaRepository lecturaRepository;

    public LecturaServiceImpl(LecturaRepository lecturaRepository) {
        this.lecturaRepository = lecturaRepository;
    }

    @Override
    public Page<Lectura> buscar(Long sensorId, LocalDate desde, LocalDate hasta, Pageable pageable) {
        if (desde != null && hasta != null && desde.isAfter(hasta)) {
            return Page.empty(pageable);
        }
        LocalDateTime inicio = (desde == null) ? null : desde.atStartOfDay();
        LocalDateTime fin = (hasta == null) ? null : hasta.plusDays(1).atStartOfDay();
        return lecturaRepository.buscar(sensorId, inicio, fin, pageable);
    }

    @Override
    public long contar() {
        return lecturaRepository.count();
    }

    @Override
    public long contarPorSensor(Long sensorId) {
        return lecturaRepository.countBySensorId(sensorId);
    }

    @Override
    public Optional<Lectura> ultimaLectura(Long sensorId) {
        return lecturaRepository.findFirstBySensorIdOrderByFechaHoraDesc(sensorId);
    }
}