package com.daw.parcelas.service;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;

import java.util.List;
import java.util.Map;

public interface ProduccionService {

    List<Produccion> buscar(Producto producto, Calidad calidad);

    Produccion buscarPorId(Long id);

    Produccion guardar(Produccion produccion);

    void eliminar(Long id);

    double kilosTotales();

    long contarPorCalidad(Calidad calidad);

    List<Produccion> ultimas();

    Map<Producto, Double> kilosPorProducto();
}
