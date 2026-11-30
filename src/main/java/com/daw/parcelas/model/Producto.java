package com.daw.parcelas.model;

import lombok.Getter;
@Getter
public enum Producto {

    ACEITUNA("Aceituna"),
    ALMENDRA("Almendra"),
    UVA("Uva"),
    NARANJA("Naranja"),
    LIMON("Limón"),
    PISTACHO("Pistacho"),
    TOMATE("Tomate"),
    PIMIENTO("Pimiento"),
    TRIGO("Trigo");

    private final String etiqueta;

    Producto(String etiqueta) {
        this.etiqueta = etiqueta;
    }
}
