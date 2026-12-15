package com.daw.parcelas.service;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import com.daw.parcelas.repository.ProduccionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProduccionServiceImpl implements ProduccionService {

    private final ProduccionRepository produccionRepository;

    public ProduccionServiceImpl(ProduccionRepository produccionRepository) {
        this.produccionRepository = produccionRepository;
    }

    @Override
    public List<Produccion> getAllProducciones() {
        return produccionRepository.findAllByOrderByFechaRecoleccionDesc();
    }

    @Override
    public List<Produccion> buscar(Producto producto, Calidad calidad, Long parcelaId) {
        return produccionRepository.buscar(producto, calidad, parcelaId);
    }

    @Override
    public List<Produccion> listarPorParcela(Long parcelaId) {
        return produccionRepository.findByParcelaIdOrderByFechaRecoleccionDesc(parcelaId);
    }

    @Override
    public Produccion getProduccionById(Long id) {
        return produccionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Producción con id " + id + " no encontrada"));
    }

    @Override
    @Transactional
    public void saveProduccion(Produccion produccion) {
        produccionRepository.save(produccion);
    }

    @Override
    @Transactional
    public void deleteProduccionById(Long id) {
        produccionRepository.deleteById(id);
    }

    @Override
    public double kilosTotales() {
        return produccionRepository.sumarKilosTotales();
    }

    @Override
    public long contarPorCalidad(Calidad calidad) {
        return produccionRepository.countByCalidad(calidad);
    }

    @Override
    public List<Produccion> ultimas() {
        return produccionRepository.findTop5ByOrderByFechaRecoleccionDesc();
    }
}