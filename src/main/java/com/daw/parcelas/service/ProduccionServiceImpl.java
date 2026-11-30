package com.daw.parcelas.service;
import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Producto;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.repository.ProduccionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class ProduccionServiceImpl implements ProduccionService{

    private final ProduccionRepository produccionRepository;

    public ProduccionServiceImpl(
            ProduccionRepository produccionRepository) {
        this.produccionRepository = produccionRepository;
    }

    @Override
    public List<Produccion> buscar(Producto producto, Calidad calidad) {
        return produccionRepository.findAllByOrderByFechaRecoleccionDesc()
                .stream()
                .filter(produccion ->
                        producto == null
                                || produccion.getProducto() == producto)
                .filter(produccion ->
                        calidad == null
                                || produccion.getCalidad() == calidad)
                .toList();
    }

    @Override
    public Produccion buscarPorId(Long id) {
        return produccionRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No existe la producción con id " + id));
    }

    @Override
    public Produccion guardar(Produccion produccion) {
        return produccionRepository.save(produccion);
    }

    @Override
    public void eliminar(Long id) {
        produccionRepository.deleteById(id);
    }

    @Override
    public double kilosTotales() {
        return produccionRepository.findAll()
                .stream()
                .mapToDouble(produccion -> produccion.getCantidadKg())
                .sum();
    }

    @Override
    public long contarPorCalidad(Calidad calidad) {
        return produccionRepository.countByCalidad(calidad);
    }

    @Override
    public List<Produccion> ultimas() {
        return produccionRepository
                .findTop5ByOrderByFechaRecoleccionDesc();
    }

}
