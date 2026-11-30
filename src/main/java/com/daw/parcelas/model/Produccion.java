package com.daw.parcelas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Produccion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "{produccion.producto.obligatorio}")
    @Enumerated(EnumType.STRING)
    private Producto producto;

    @NotNull(message = "{produccion.cantidad.obligatoria}")
    @DecimalMin(
            value = "0",
            inclusive = false,
            message = "{produccion.cantidad.rango}")
    @DecimalMax(
            value = "1000000",
            message = "{produccion.cantidad.rango}")
    private Double cantidadKg;

    @NotNull(message = "{produccion.fecha.obligatoria}")
    @PastOrPresent(message = "{produccion.fecha.futura}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaRecoleccion;

    @NotNull(message = "{produccion.calidad.obligatoria}")
    @Enumerated(EnumType.STRING)
    private Calidad calidad;
}
