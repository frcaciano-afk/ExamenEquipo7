package com.example.examenequipo7.model;

public enum EstadoVehiculo {
    RECIBIDO("Recibido"),
    EN_REPARACION("En reparación"),
    LISTO("Listo"),
    ENTREGADO("Entregado");

    private final String etiqueta;

    EstadoVehiculo(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
