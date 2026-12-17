package com.example.examenequipo7.repository;

import com.example.examenequipo7.dao.VehiculoDAO;
import com.example.examenequipo7.dao.impl.VehiculoDAOImpl;
import com.example.examenequipo7.model.EstadoVehiculo;
import com.example.examenequipo7.model.Vehiculo;

import java.sql.SQLException;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class VehiculoRepository {

    private final VehiculoDAO vehiculoDAO;

    public VehiculoRepository() {
        this(new VehiculoDAOImpl());
    }

    public VehiculoRepository(VehiculoDAO vehiculoDAO) {
        if (vehiculoDAO == null) {
            throw new IllegalArgumentException("vehiculoDAO no puede ser nulo");
        }
        this.vehiculoDAO = vehiculoDAO;
    }

    public void guardar(Vehiculo vehiculo) throws SQLException {
        validarVehiculo(vehiculo);
        vehiculoDAO.insertar(vehiculo);
    }

    public Optional<Vehiculo> buscarPorPatente(String patente) throws SQLException {
        if (patente == null || patente.isBlank()) {
            return Optional.empty();
        }
        return vehiculoDAO.buscarPorPatente(patente.trim().toUpperCase(Locale.ROOT));
    }

    public List<Vehiculo> listarTodos() throws SQLException {
        return vehiculoDAO.listarTodos();
    }

    public List<Vehiculo> listarPorRutPropietario(String rutPropietario) throws SQLException {
        if (rutPropietario == null || rutPropietario.isBlank()) {
            return List.of();
        }
        return vehiculoDAO.listarPorRutPropietario(rutPropietario.trim());
    }

    public boolean actualizar(Vehiculo vehiculo) throws SQLException {
        validarVehiculo(vehiculo);
        return vehiculoDAO.actualizar(vehiculo);
    }

    public boolean actualizarEstado(String patente, EstadoVehiculo nuevoEstado) throws SQLException {
        if (patente == null || patente.isBlank()) {
            throw new IllegalArgumentException("La patente es obligatoria");
        }
        if (nuevoEstado == null) {
            throw new IllegalArgumentException("El nuevo estado del vehículo es obligatorio");
        }
        return vehiculoDAO.actualizarEstado(patente.trim().toUpperCase(Locale.ROOT), nuevoEstado);
    }

    public boolean eliminarPorPatente(String patente) throws SQLException {
        if (patente == null || patente.isBlank()) {
            return false;
        }
        return vehiculoDAO.eliminarPorPatente(patente.trim().toUpperCase(Locale.ROOT));
    }

    private void validarVehiculo(Vehiculo vehiculo) {
        if (vehiculo == null) {
            throw new IllegalArgumentException("El vehículo no puede ser nulo");
        }
        if (vehiculo.getPatente() == null || vehiculo.getPatente().isBlank()) {
            throw new IllegalArgumentException("La patente del vehículo es obligatoria");
        }
        if (vehiculo.getPropietario() == null || vehiculo.getPropietario().getRut() == null || vehiculo.getPropietario().getRut().isBlank()) {
            throw new IllegalArgumentException("El vehículo debe tener un propietario con RUT válido");
        }
    }
}
