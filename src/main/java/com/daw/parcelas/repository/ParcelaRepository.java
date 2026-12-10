package com.daw.parcelas.repository;

import com.daw.parcelas.model.Parcela;
import com.daw.parcelas.model.TipoCultivo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ParcelaRepository extends JpaRepository<Parcela, Long> {

    List<Parcela> findAllByOrderByNombreAsc();

    List<Parcela> findByTipoCultivo(TipoCultivo tipoCultivo);

    @Query("SELECT COALESCE(SUM(p.superficie), 0.0) FROM Parcela p")
    double sumarSuperficieTotal();

    @Query("""
           SELECT p FROM Parcela p
           WHERE (:texto IS NULL OR :texto = ''
                  OR LOWER(p.nombre) LIKE LOWER(CONCAT('%', :texto, '%'))
                  OR LOWER(p.ubicacion) LIKE LOWER(CONCAT('%', :texto, '%')))
             AND (:cultivo IS NULL OR p.tipoCultivo = :cultivo)
           ORDER BY p.nombre ASC
           """)
    List<Parcela> buscar(@Param("texto") String texto, @Param("cultivo") TipoCultivo cultivo);
}