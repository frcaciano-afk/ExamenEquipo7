package com.example.examenequipo7.model;

import java.util.Locale;

public class Auto extends Vehiculo{
    private int cantidadPuertas;
    private String combustible;

    public Auto(
            String patente,
            String marca,
            String modelo,
            int anioFabricacion,
            int kilometraje,
            Propietario propietario,
            int cantidadPuertas,
            String combustible
    ) {
        super(patente, marca, modelo, anioFabricacion, kilometraje, propietario);
        setCantidadPuertas(cantidadPuertas);
        setCombustible(combustible);
    }

    @Override
    protected String validarPatente(String patente) {
        if (patente == null) {
            throw new IllegalArgumentException("La patente del auto es obligatoria.");
        }
        String limpia = patente.trim().toUpperCase(Locale.ROOT);
        if (!limpia.matches("([A-Z]{4}\\d{2}|[A-Z]{2}\\d{4})")) {
            throw new IllegalArgumentException(
                    "La patente del auto debe tener 4 letras y 2 dígitos (ej. BCDF12) o 2 letras y 4 dígitos (ej. AB1234)."
            );
        }
        return limpia;
    }

    @Override
    public double calcularCostoMantencion() {
        double costo = 45000.0;
        if ("diésel".equalsIgnoreCase(combustible) || "diesel".equalsIgnoreCase(combustible)) {
            costo += 12000.0;
        } else if ("eléctrico".equalsIgnoreCase(combustible) || "electrico".equalsIgnoreCase(combustible)) {
            costo -= 10000.0;
        }
        return costo;
    }

    public int getCantidadPuertas() {
        return cantidadPuertas;
    }

    public void setCantidadPuertas(int cantidadPuertas) {
        if (cantidadPuertas < 2 || cantidadPuertas > 5) {
            throw new IllegalArgumentException("La cantidad de puertas debe estar entre 2 y 5.");
        }
        this.cantidadPuertas = cantidadPuertas;
    }

    public String getCombustible() {
        return combustible;
    }

    public void setCombustible(String combustible) {
        if (combustible == null || combustible.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de combustible es obligatorio.");
        }
        String normalizado = combustible.trim().toLowerCase(Locale.ROOT);
        if ("diesel".equals(normalizado)) {
            normalizado = "diésel";
        } else if ("electrico".equals(normalizado)) {
            normalizado = "eléctrico";
        }
        if (!normalizado.equals("bencina") && !normalizado.equals("diésel") && !normalizado.equals("eléctrico")) {
            throw new IllegalArgumentException(
                    "El combustible debe ser bencina, diésel o eléctrico."
            );
        }
        this.combustible = normalizado;
    }
}
