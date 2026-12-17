package com.example.examenequipo7.dao.impl;

import com.example.examenequipo7.ConexionBD;
import com.example.examenequipo7.dao.VehiculoDAO;
import com.example.examenequipo7.model.Auto;
import com.example.examenequipo7.model.Camion;
import com.example.examenequipo7.model.EstadoVehiculo;
import com.example.examenequipo7.model.Motocicleta;
import com.example.examenequipo7.model.Propietario;
import com.example.examenequipo7.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class VehiculoDAOImpl implements VehiculoDAO {

    private static final String SQL_SELECT_PROPIETARIO_ID =
            "SELECT id_propietario FROM propietario WHERE rut = ?";

    private static final String SQL_INSERT =
            "INSERT INTO vehiculo (" +
                    "patente, marca, modelo, anio_fabricacion, kilometraje, estado, tipo_vehiculo, id_propietario, " +
                    "cantidad_puertas, combustible, capacidad_carga_toneladas, cantidad_ejes, cilindrada, tipo_uso" +
                    ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_BASE_SELECT =
            "SELECT v.patente, v.marca, v.modelo, v.anio_fabricacion, v.kilometraje, v.estado, v.tipo_vehiculo, " +
                    "v.cantidad_puertas, v.combustible, v.capacidad_carga_toneladas, v.cantidad_ejes, v.cilindrada, v.tipo_uso, " +
                    "p.rut, p.nombre_completo, p.telefono " +
                    "FROM vehiculo v " +
                    "INNER JOIN propietario p ON v.id_propietario = p.id_propietario";

    private static final String SQL_SELECT_BY_PATENTE =
            SQL_BASE_SELECT + " WHERE v.patente = ?";

    private static final String SQL_SELECT_ALL =
            SQL_BASE_SELECT + " ORDER BY v.patente ASC";

    private static final String SQL_SELECT_BY_RUT =
            SQL_BASE_SELECT + " WHERE p.rut = ? ORDER BY v.patente ASC";

    private static final String SQL_UPDATE =
            "UPDATE vehiculo SET " +
                    "marca = ?, modelo = ?, anio_fabricacion = ?, kilometraje = ?, estado = ?, tipo_vehiculo = ?, id_propietario = ?, " +
                    "cantidad_puertas = ?, combustible = ?, capacidad_carga_toneladas = ?, cantidad_ejes = ?, cilindrada = ?, tipo_uso = ? " +
                    "WHERE patente = ?";

    private static final String SQL_UPDATE_ESTADO =
            "UPDATE vehiculo SET estado = ? WHERE patente = ?";

    private static final String SQL_DELETE_BY_PATENTE =
            "DELETE FROM vehiculo WHERE patente = ?";

    @Override
    public void insertar(Vehiculo vehiculo) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            int idPropietario = obtenerIdPropietarioPorRut(conn, vehiculo.getPropietario().getRut());
            try (PreparedStatement ps = conn.prepareStatement(SQL_INSERT)) {
                ps.setString(1, vehiculo.getPatente());
                ps.setString(2, vehiculo.getMarca());
                ps.setString(3, vehiculo.getModelo());
                ps.setInt(4, vehiculo.getAnioFabricacion());
                ps.setInt(5, vehiculo.getKilometraje());
                ps.setString(6, vehiculo.getEstado().name());
                ps.setString(7, obtenerTipoVehiculo(vehiculo));
                ps.setInt(8, idPropietario);
                rellenarCamposSubtipo(ps, 9, vehiculo);
                ps.executeUpdate();
            }
        }
    }

    @Override
    public Optional<Vehiculo> buscarPorPatente(String patente) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_PATENTE)) {
            ps.setString(1, patente == null ? null : patente.trim().toUpperCase(Locale.ROOT));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapearVehiculo(rs));
                }
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Vehiculo> listarTodos() throws SQLException {
        List<Vehiculo> vehiculos = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_ALL);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                vehiculos.add(mapearVehiculo(rs));
            }
        }
        return vehiculos;
    }

    @Override
    public List<Vehiculo> listarPorRutPropietario(String rutPropietario) throws SQLException {
        List<Vehiculo> vehiculos = new ArrayList<>();
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_SELECT_BY_RUT)) {
            ps.setString(1, rutPropietario == null ? null : rutPropietario.trim());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    vehiculos.add(mapearVehiculo(rs));
                }
            }
        }
        return vehiculos;
    }

    @Override
    public boolean actualizar(Vehiculo vehiculo) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            int idPropietario = obtenerIdPropietarioPorRut(conn, vehiculo.getPropietario().getRut());
            try (PreparedStatement ps = conn.prepareStatement(SQL_UPDATE)) {
                ps.setString(1, vehiculo.getMarca());
                ps.setString(2, vehiculo.getModelo());
                ps.setInt(3, vehiculo.getAnioFabricacion());
                ps.setInt(4, vehiculo.getKilometraje());
                ps.setString(5, vehiculo.getEstado().name());
                ps.setString(6, obtenerTipoVehiculo(vehiculo));
                ps.setInt(7, idPropietario);
                rellenarCamposSubtipo(ps, 8, vehiculo);
                ps.setString(14, vehiculo.getPatente());
                return ps.executeUpdate() > 0;
            }
        }
    }

    @Override
    public boolean actualizarEstado(String patente, EstadoVehiculo nuevoEstado) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_UPDATE_ESTADO)) {
            ps.setString(1, nuevoEstado.name());
            ps.setString(2, patente == null ? null : patente.trim().toUpperCase(Locale.ROOT));
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean eliminarPorPatente(String patente) throws SQLException {
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(SQL_DELETE_BY_PATENTE)) {
            ps.setString(1, patente == null ? null : patente.trim().toUpperCase(Locale.ROOT));
            return ps.executeUpdate() > 0;
        }
    }

    private int obtenerIdPropietarioPorRut(Connection conn, String rut) throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(SQL_SELECT_PROPIETARIO_ID)) {
            ps.setString(1, rut);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_propietario");
                }
                throw new SQLException("No existe un propietario registrado con el RUT: " + rut);
            }
        }
    }

    private String obtenerTipoVehiculo(Vehiculo vehiculo) {
        if (vehiculo instanceof Auto) {
            return "AUTO";
        }
        if (vehiculo instanceof Camion) {
            return "CAMION";
        }
        if (vehiculo instanceof Motocicleta) {
            return "MOTOCICLETA";
        }
        throw new IllegalArgumentException("Tipo de vehículo no soportado: " + vehiculo.getClass().getName());
    }

    private void rellenarCamposSubtipo(PreparedStatement ps, int indiceInicial, Vehiculo vehiculo) throws SQLException {
        ps.setNull(indiceInicial, Types.INTEGER);
        ps.setNull(indiceInicial + 1, Types.VARCHAR);
        ps.setNull(indiceInicial + 2, Types.DECIMAL);
        ps.setNull(indiceInicial + 3, Types.INTEGER);
        ps.setNull(indiceInicial + 4, Types.INTEGER);
        ps.setNull(indiceInicial + 5, Types.VARCHAR);

        if (vehiculo instanceof Auto auto) {
            ps.setInt(indiceInicial, auto.getCantidadPuertas());
            ps.setString(indiceInicial + 1, auto.getCombustible());
        } else if (vehiculo instanceof Camion camion) {
            ps.setDouble(indiceInicial + 2, camion.getCapacidadCargaToneladas());
            ps.setInt(indiceInicial + 3, camion.getCantidadEjes());
        } else if (vehiculo instanceof Motocicleta moto) {
            ps.setInt(indiceInicial + 4, moto.getCilindrada());
            ps.setString(indiceInicial + 5, moto.getTipoUso());
        }
    }

    private Vehiculo mapearVehiculo(ResultSet rs) throws SQLException {
        Propietario propietario = new Propietario(
                rs.getString("rut"),
                rs.getString("nombre_completo"),
                rs.getString("telefono")
        );

        String patente = rs.getString("patente");
        String marca = rs.getString("marca");
        String modelo = rs.getString("modelo");
        int anioFabricacion = rs.getInt("anio_fabricacion");
        int kilometraje = rs.getInt("kilometraje");
        EstadoVehiculo estado = EstadoVehiculo.valueOf(rs.getString("estado"));
        String tipo = rs.getString("tipo_vehiculo").trim().toUpperCase(Locale.ROOT);

        Vehiculo vehiculo = switch (tipo) {
            case "AUTO" -> new Auto(
                    patente,
                    marca,
                    modelo,
                    anioFabricacion,
                    kilometraje,
                    propietario,
                    rs.getInt("cantidad_puertas"),
                    rs.getString("combustible")
            );
            case "CAMION" -> new Camion(
                    patente,
                    marca,
                    modelo,
                    anioFabricacion,
                    kilometraje,
                    propietario,
                    rs.getDouble("capacidad_carga_toneladas"),
                    rs.getInt("cantidad_ejes")
            );
            case "MOTOCICLETA" -> new Motocicleta(
                    patente,
                    marca,
                    modelo,
                    anioFabricacion,
                    kilometraje,
                    propietario,
                    rs.getInt("cilindrada"),
                    rs.getString("tipo_uso")
            );
            default -> throw new SQLException("Tipo de vehículo desconocido en BD: " + tipo);
        };

        vehiculo.setEstado(estado);
        return vehiculo;
    }
}
