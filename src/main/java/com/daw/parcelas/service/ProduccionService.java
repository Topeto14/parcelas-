package com.daw.parcelas.service;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;

import java.util.List;

public interface ProduccionService {

    List<Produccion> getAllProducciones();

    List<Produccion> buscar(Producto producto, Calidad calidad, Long parcelaId);

    List<Produccion> listarPorParcela(Long parcelaId);

    Produccion getProduccionById(Long id);

    void saveProduccion(Produccion produccion);

    void deleteProduccionById(Long id);

    double kilosTotales();

    long contarPorCalidad(Calidad calidad);

    List<Produccion> ultimas();
}