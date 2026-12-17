package com.example.examenequipo7.dao;

import com.example.examenequipo7.model.Propietario;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface PropietarioDAO {
    void insertar(Propietario propietario) throws SQLException;
    Optional<Propietario> buscarPorRut(String rut) throws SQLException;
    List<Propietario> listarTodos() throws SQLException;
    boolean actualizar(Propietario propietario) throws SQLException;
    boolean eliminarPorRut(String rut) throws SQLException;
}
