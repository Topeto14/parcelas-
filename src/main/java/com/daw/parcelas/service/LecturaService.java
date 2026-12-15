package com.daw.parcelas.service;

import com.daw.parcelas.model.Lectura;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.Optional;

public interface LecturaService {
    Page<Lectura> buscar(Long sensorId, LocalDate desde, LocalDate hasta, Pageable pageable);
    long contar();
    long contarPorSensor(Long sensorId);
    Optional<Lectura> ultimaLectura(Long sensorId);
}