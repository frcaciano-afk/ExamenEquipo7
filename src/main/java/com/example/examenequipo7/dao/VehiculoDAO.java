package com.example.examenequipo7.dao;

import com.example.examenequipo7.model.EstadoVehiculo;
import com.example.examenequipo7.model.Vehiculo;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface VehiculoDAO {
    void insertar(Vehiculo vehiculo) throws SQLException;
    Optional<Vehiculo> buscarPorPatente(String patente) throws SQLException;
    List<Vehiculo> listarTodos() throws SQLException;
    List<Vehiculo> listarPorRutPropietario(String rutPropietario) throws SQLException;
    boolean actualizar(Vehiculo vehiculo) throws SQLException;
    boolean actualizarEstado(String patente, EstadoVehiculo nuevoEstado) throws SQLException;
    boolean eliminarPorPatente(String patente) throws SQLException;
}
