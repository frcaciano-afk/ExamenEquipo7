package com.example.examenequipo7.model;

import java.time.Year;

public abstract class Vehiculo implements Mantenible{
    private final String patente;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private int kilometraje;
    private EstadoVehiculo estado;
    private Propietario propietario;

    protected Vehiculo(
            String patente,
            String marca,
            String modelo,
            int anioFabricacion,
            int kilometraje,
            Propietario propietario
    ) {
        this.patente = validarPatente(patente);
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setKilometraje(kilometraje);
        setPropietario(propietario);
        this.estado = EstadoVehiculo.RECIBIDO;
    }

    protected abstract String validarPatente(String patente);

    public abstract double calcularCostoMantencion();

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca del vehículo es obligatoria.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo del vehículo es obligatorio.");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        int anioActual = Year.now().getValue();
        if (anioFabricacion < 1980 || anioFabricacion > anioActual) {
            throw new IllegalArgumentException(
                    "El año de fabricación debe estar entre 1980 y " + anioActual + "."
            );
        }
        this.anioFabricacion = anioFabricacion;
    }

    public int getKilometraje() {
        return kilometraje;
    }

    public void setKilometraje(int kilometraje) {
        if (kilometraje < 0) {
            throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
        }
        this.kilometraje = kilometraje;
    }

    public EstadoVehiculo getEstado() {
        return estado;
    }

    public void setEstado(EstadoVehiculo estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado del vehículo es obligatorio.");
        }
        this.estado = estado;
    }

    public Propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(Propietario propietario) {
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario del vehículo es obligatorio.");
        }
        this.propietario = propietario;
    }

    @Override
    public String obtenerResumenMantencion() {
        return "Vehiculo " + patente + " (" + marca + " " + modelo + ") - Costo mantencion: $" + calcularCostoMantencion();
    }
}
