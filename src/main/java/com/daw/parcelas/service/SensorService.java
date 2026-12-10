package com.daw.parcelas.service;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;

import java.util.List;

public interface SensorService {
    List<Sensor> listarTodos();
    List<Sensor> listarPorParcela(Long parcelaId);
    Sensor buscarPorId(Long id);
    Sensor guardar(Sensor sensor);
    int eliminar(Long id);
    long contar();
    boolean codigoEnUso(String codigo, Long idActual);
    List<Sensor> buscar(Long parcelaId, TipoSensor tipo);
}