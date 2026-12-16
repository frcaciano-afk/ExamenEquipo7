package com.example.examenequipo7.model;

import java.util.Locale;

public class Camion extends Vehiculo{
    private double capacidadCargaToneladas;
    private int cantidadEjes;

    public Camion(
            String patente,
            String marca,
            String modelo,
            int anioFabricacion,
            int kilometraje,
            Propietario propietario,
            double capacidadCargaToneladas,
            int cantidadEjes
    ) {
        super(patente, marca, modelo, anioFabricacion, kilometraje, propietario);
        setCapacidadCargaToneladas(capacidadCargaToneladas);
        setCantidadEjes(cantidadEjes);
    }

    @Override
    protected String validarPatente(String patente) {
        if (patente == null) {
            throw new IllegalArgumentException("La patente del camión es obligatoria.");
        }
        String limpia = patente.trim().toUpperCase(Locale.ROOT);
        if (!limpia.matches("([A-Z]{4}\\d{2}|[A-Z]{2}\\d{4})")) {
            throw new IllegalArgumentException(
                    "La patente del camión debe tener 4 letras y 2 dígitos (ej. BCDF12) o 2 letras y 4 dígitos (ej. AB1234)."
            );
        }
        return limpia;
    }

    @Override
    public double calcularCostoMantencion() {
        return 80000.0 + (cantidadEjes * 15000.0);
    }

    public double getCapacidadCargaToneladas() {
        return capacidadCargaToneladas;
    }

    public void setCapacidadCargaToneladas(double capacidadCargaToneladas) {
        if (capacidadCargaToneladas <= 0 || capacidadCargaToneladas > 45.0) {
            throw new IllegalArgumentException(
                    "La capacidad de carga debe ser mayor que 0 y hasta 45 toneladas."
            );
        }
        this.capacidadCargaToneladas = capacidadCargaToneladas;
    }

    public int getCantidadEjes() {
        return cantidadEjes;
    }

    public void setCantidadEjes(int cantidadEjes) {
        if (cantidadEjes < 2 || cantidadEjes > 9) {
            throw new IllegalArgumentException("La cantidad de ejes debe estar entre 2 y 9.");
        }
        this.cantidadEjes = cantidadEjes;
    }
}
