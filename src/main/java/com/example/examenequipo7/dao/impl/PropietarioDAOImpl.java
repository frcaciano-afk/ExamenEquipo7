package com.example.examenequipo7.dao.impl;

import com.example.examenequipo7.ConexionBD;
import com.example.examenequipo7.dao.PropietarioDAO;
import com.example.examenequipo7.model.Propietario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class PropietarioDAOImpl implements PropietarioDAO {
    private static final String SQL_INSERT =
            "INSERT INTO propietario (rut, nombre_completo, telefono) VALUES (?, ?, ?)";

    private static final String SQL_SELECT_BY_RUT =
            "SELECT rut, nombre_completo, telefono FROM propietario WHERE rut = ?";

    private static final String SQL_SELECT_ALL =
            "SELECT rut, nombre_completo, telefono FROM propietario ORDER BY nombre_completo ASC";

    private static final String SQL_UPDATE =
            "UPDATE propietario SET nombre_completo = ?, telefono = ? WHERE rut = ?";

    private static final String SQL_DELETE_BY_RUT =
            "DELETE FROM propietario WHERE rut = ?";

    @Override
    public void insertar(Propietario propietario) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
            ps.setString(1, propietario.getRut());
            ps.setString(2, propietario.getNombreCompleto());
            ps.setString(3, propietario.getTelefono());
            ps.executeUpdate();
        }
    }

    @Override
    public Optional<Propietario> buscarPorRut(String rut) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_RUT)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearPropietario(rs));
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Propietario> listarTodos() throws SQLException {
        List<Propietario> propietarios = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                propietarios.add(mapearPropietario(rs));
            }
        }
        return propietarios;
    }

    @Override
    public boolean actualizar(Propietario propietario) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
            ps.setString(1, propietario.getNombreCompleto());
            ps.setString(2, propietario.getTelefono());
            ps.setString(3, propietario.getRut());
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminarPorRut(String rut) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE_BY_RUT)) {
            ps.setString(1, rut);
            return ps.executeUpdate() > 0;
        }
    }

    private Propietario mapearPropietario(ResultSet rs) throws SQLException {
        return new Propietario(
                rs.getString("rut"),
                rs.getString("nombre_completo"),
                rs.getString("telefono")
        );
    }
}
