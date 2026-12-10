package com.daw.parcelas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "sensor")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Sensor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "{sensor.codigo.obligatorio}")
    @Size(max = 20, message = "{sensor.codigo.longitud}")
    @Column(nullable = false, unique = true, length = 20)
    private String codigo;

    @NotNull(message = "{sensor.tipo.obligatorio}")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private TipoSensor tipo;

    @NotNull(message = "{sensor.fecha.obligatoria}")
    @PastOrPresent(message = "{sensor.fecha.futura}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "fecha_instalacion", nullable = false)
    private LocalDate fechaInstalacion;

    @NotNull(message = "{sensor.parcela.obligatoria}")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "parcela_id", nullable = false)
    private Parcela parcela;

    @Size(max = 100)
    @Column(length = 100)
    private String name;

    @Size(max = 100)
    @Column(length = 100)
    private String model;

    @Column(name = "unidad_medida", length = 20)
    private String unidadMedida;

    @Size(max = 30)
    @Column(length = 30)
    private String estado;

    private Double latitud;

    private Double longitud;

    @Column(name = "creado_en", updatable = false)
    private LocalDateTime creadoEn;

    @Column(name = "actualizado_en")
    private LocalDateTime actualizadoEn;

    @PrePersist
    protected void onCreate() {
        this.creadoEn = LocalDateTime.now();
        this.actualizadoEn = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.actualizadoEn = LocalDateTime.now();
    }
}