package com.daw.parcelas.model;

public enum TipoSensor {
    HUMEDAD_SUELO("Humedad del suelo", "%"),
    TEMPERATURA("Temperatura", "°C"),
    CONDUCTIVIDAD("Conductividad eléctrica", "dS/m"),
    PH("pH del suelo", "pH"),
    AGUA("Caudal de agua", "L/h"),
    LUZ("Luminosidad", "lux");

    private final String descripcion;
    private final String unidad;

    TipoSensor(String descripcion, String unidad) {
        this.descripcion = descripcion;
        this.unidad = unidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getUnidad() {
        return unidad;
    }
}