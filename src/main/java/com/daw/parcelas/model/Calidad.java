package com.daw.parcelas.model;

import lombok.Getter;

@Getter
public enum Calidad {

    EXTRA("Extra"),
    PRIMERA("Primera"),
    SEGUNDA("Segunda");

    private final String etiqueta;

    Calidad(String etiqueta) {
        this.etiqueta = etiqueta;
    }
}
