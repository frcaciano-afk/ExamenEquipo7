package com.example.examenequipo7.repository;

import com.example.examenequipo7.dao.PropietarioDAO;
import com.example.examenequipo7.dao.impl.PropietarioDAOImpl;
import com.example.examenequipo7.model.Propietario;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class PropietarioRepository {

    private final PropietarioDAO propietarioDAO;

    public PropietarioRepository() {
        this(new PropietarioDAOImpl());
    }

    public PropietarioRepository(PropietarioDAO propietarioDAO) {
        if (propietarioDAO == null) {
            throw new IllegalArgumentException("propietarioDAO no puede ser nulo");
        }
        this.propietarioDAO = propietarioDAO;
    }

    public void guardar(Propietario propietario) throws SQLException {
        validarPropietario(propietario);
        propietarioDAO.insertar(propietario);
    }

    public Optional<Propietario> buscarPorRut(String rut) throws SQLException {
        if (rut == null || rut.isBlank()) {
            return Optional.empty();
        }
        return propietarioDAO.buscarPorRut(rut.trim());
    }

    public List<Propietario> listarTodos() throws SQLException {
        return propietarioDAO.listarTodos();
    }

    public boolean actualizar(Propietario propietario) throws SQLException {
        validarPropietario(propietario);
        return propietarioDAO.actualizar(propietario);
    }

    public boolean eliminarPorRut(String rut) throws SQLException {
        if (rut == null || rut.isBlank()) {
            return false;
        }
        return propietarioDAO.eliminarPorRut(rut.trim());
    }

    private void validarPropietario(Propietario propietario) {
        if (propietario == null) {
            throw new IllegalArgumentException("El propietario no puede ser nulo");
        }
        if (propietario.getRut() == null || propietario.getRut().isBlank()) {
            throw new IllegalArgumentException("El RUT del propietario es obligatorio");
        }
        if (propietario.getNombreCompleto() == null || propietario.getNombreCompleto().isBlank()) {
            throw new IllegalArgumentException("El nombre completo del propietario es obligatorio");
        }
        if (propietario.getTelefono() == null || propietario.getTelefono().isBlank()) {
            throw new IllegalArgumentException("El teléfono del propietario es obligatorio");
        }
    }
}
