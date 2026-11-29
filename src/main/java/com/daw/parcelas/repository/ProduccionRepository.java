package com.daw.parcelas.repository;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProduccionRepository extends JpaRepository<Produccion, Long> {

    public List<Produccion> findAllByOrderByFechaRecoleccionDesc();

    public List<Produccion> findTop5ByOrderByFechaRecoleccionDesc();

    public long countByCalidad(Calidad calidad);
}