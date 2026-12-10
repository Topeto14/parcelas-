package com.daw.parcelas.repository;

import com.daw.parcelas.model.Calidad;
import com.daw.parcelas.model.Produccion;
import com.daw.parcelas.model.Producto;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProduccionRepository extends JpaRepository<Produccion, Long> {

    long countByParcelaId(Long parcelaId);

    long countByCalidad(Calidad calidad);

    @Query("SELECT COALESCE(SUM(p.cantidadKg), 0.0) FROM Produccion p")
    double sumarKilosTotales();

    List<Produccion> findByParcelaIdOrderByFechaRecoleccionDesc(Long parcelaId);

    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findAllByOrderByFechaRecoleccionDesc();

    @EntityGraph(attributePaths = "parcela")
    List<Produccion> findTop5ByOrderByFechaRecoleccionDesc();

    @Query("""
           SELECT p FROM Produccion p
           WHERE (:producto IS NULL OR p.producto = :producto)
             AND (:calidad IS NULL OR p.calidad = :calidad)
             AND (:parcelaId IS NULL OR p.parcela.id = :parcelaId)
           ORDER BY p.fechaRecoleccion DESC
           """)
    List<Produccion> buscar(@Param("producto") Producto producto,
                            @Param("calidad") Calidad calidad,
                            @Param("parcelaId") Long parcelaId);
}