package com.daw.parcelas.repository;

import com.daw.parcelas.model.Sensor;
import com.daw.parcelas.model.TipoSensor;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SensorRepository extends JpaRepository<Sensor, Long> {

    List<Sensor> findByParcelaIdOrderByCodigoAsc(Long parcelaId);

    long countByParcelaId(Long parcelaId);

    Optional<Sensor> findByCodigoIgnoreCase(String codigo);

    @EntityGraph(attributePaths = "parcela")
    List<Sensor> findAllByOrderByCodigoAsc();

    @EntityGraph(attributePaths = "parcela")
    @Query("""
           SELECT s FROM Sensor s
           WHERE (:parcelaId IS NULL OR s.parcela.id = :parcelaId)
             AND (:tipo IS NULL OR s.tipo = :tipo)
           ORDER BY s.codigo ASC
           """)
    List<Sensor> buscar(@Param("parcelaId") Long parcelaId, @Param("tipo") TipoSensor tipo);
}