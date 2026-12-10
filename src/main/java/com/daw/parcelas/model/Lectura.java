package com.daw.parcelas.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Entity
@Table(
        name = "lectura",
        indexes = @Index(name = "idx_lectura_sensor_fecha", columnList = "sensor_id, fecha_hora")
)
public class Lectura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_hora", nullable = false)
    private LocalDateTime fechaHora;

    @Column(nullable = false)
    private Double valor;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "sensor_id", nullable = false)
    private Sensor sensor;

    public Lectura(LocalDateTime fechaHora, Double valor, Sensor sensor) {
        this.fechaHora = fechaHora;
        this.valor = valor;
        this.sensor = sensor;
    }
}