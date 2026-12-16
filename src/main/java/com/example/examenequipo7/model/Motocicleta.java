package com.example.examenequipo7.model;

import java.util.Locale;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipoUso;

    public Motocicleta(
            String patente,
            String marca,
            String modelo,
            int anioFabricacion,
            int kilometraje,
            Propietario propietario,
            int cilindrada,
            String tipoUso
    ) {
        super(patente, marca, modelo, anioFabricacion, kilometraje, propietario);
        setCilindrada(cilindrada);
        setTipoUso(tipoUso);
    }

    @Override
    protected String validarPatente(String patente) {
        if (patente == null) {
            throw new IllegalArgumentException("La patente de la motocicleta es obligatoria.");
        }
        String limpia = patente.trim().toUpperCase(Locale.ROOT);
        if (!limpia.matches("[A-Z]{3}\\d{2}")) {
            throw new IllegalArgumentException(
                    "La patente de la motocicleta debe tener 3 letras y 2 dígitos (ej. BCD12)."
            );
        }
        return limpia;
    }

    @Override
    public double calcularCostoMantencion() {
        double costo = 28000.0;
        if (cilindrada > 250) {
            costo += 7000.0;
        }
        return costo;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        if (cilindrada < 50 || cilindrada > 2000) {
            throw new IllegalArgumentException("La cilindrada debe estar entre 50 y 2000 cc.");
        }
        this.cilindrada = cilindrada;
    }

    public String getTipoUso() {
        return tipoUso;
    }

    public void setTipoUso(String tipoUso) {
        if (tipoUso == null || tipoUso.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de uso de la motocicleta es obligatorio.");
        }
        String normalizado = tipoUso.trim().toLowerCase(Locale.ROOT);
        if (!normalizado.equals("urbana") && !normalizado.equals("deportiva") && !normalizado.equals("todoterreno")) {
            throw new IllegalArgumentException(
                    "El tipo de uso debe ser urbana, deportiva o todoterreno."
            );
        }
        this.tipoUso = normalizado;
    }
}
