package com.daw.parcelas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Parcela {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;

    @NotBlank(message = "{parcela.nombre.obligatorio}")
    @Size(max = 60, message = "{parcela.nombre.longitud}")
    private String nombre;

    @NotBlank(message = "{parcela.ubicacion.obligatoria}")
    @Size(max = 80, message = "{parcela.ubicacion.longitud}")
    private String ubicacion;

    @NotNull(message = "{parcela.superficie.obligatoria}")
    @DecimalMin(value = "0.01", message = "{parcela.superficie.rango}")
    @DecimalMax(value = "5000", message = "{parcela.superficie.rango}")
    private Double superficie;

    @NotNull(message = "{parcela.cultivo.obligatorio}")
    @Enumerated(EnumType.STRING)
    private TipoCultivo tipoCultivo;



}
