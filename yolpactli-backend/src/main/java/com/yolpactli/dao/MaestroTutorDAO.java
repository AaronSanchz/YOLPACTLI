package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.MaestroTutor;
import com.yolpactli.modelo.enums.RolUsuario;

import java.sql.*;

/**
 * DAO de "maestro_tutor". Mismo patron que AlumnoDAO: transaccion
 * de dos tablas al insertar, JOIN al consultar.
 */
public class MaestroTutorDAO implements CRUD<MaestroTutor> {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    public void insertar(MaestroTutor maestro) {
        maestro.setRol(RolUsuario.MAESTRO_TUTOR);
        String sql = "INSERT INTO maestro_tutor (id_maestro, numero_empleado, departamento, "
                + "especialidad, telefono_contacto) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try {
                int idGenerado = usuarioDAO.insertarConConexion(maestro, conn);
                maestro.setId(idGenerado);

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, idGenerado);
                    ps.setString(2, maestro.getNumeroEmpleado());
                    ps.setString(3, maestro.getDepartamento());
                    ps.setString(4, maestro.getEspecialidad());
                    ps.setString(5, maestro.getTelefonoContacto());
                    ps.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar maestro tutor", e);
        }
    }

    @Override
    public void actualizar(MaestroTutor maestro) {
        usuarioDAO.actualizar(maestro);

        String sql = "UPDATE maestro_tutor SET numero_empleado = ?, departamento = ?, "
                + "especialidad = ?, telefono_contacto = ? WHERE id_maestro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, maestro.getNumeroEmpleado());
            ps.setString(2, maestro.getDepartamento());
            ps.setString(3, maestro.getEspecialidad());
            ps.setString(4, maestro.getTelefonoContacto());
            ps.setInt(5, maestro.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar maestro tutor", e);
        }
    }

    @Override
    public void eliminar(int id) {
        usuarioDAO.eliminar(id);
    }

    @Override
    public MaestroTutor consultarPorId(int id) {
        String sql = "SELECT u.*, m.numero_empleado, m.departamento, m.especialidad, m.telefono_contacto "
                + "FROM usuario u JOIN maestro_tutor m ON u.id_usuario = m.id_maestro "
                + "WHERE u.id_usuario = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar maestro tutor", e);
        }
        throw new UsuarioNoEncontradoException("No existe maestro tutor con id " + id);
    }

    public MaestroTutor buscarPorNumeroEmpleado(String numeroEmpleado) {
        String sql = "SELECT u.*, m.numero_empleado, m.departamento, m.especialidad, m.telefono_contacto "
                + "FROM usuario u JOIN maestro_tutor m ON u.id_usuario = m.id_maestro "
                + "WHERE m.numero_empleado = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, numeroEmpleado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar maestro tutor por numero de empleado", e);
        }
        return null;
    }

    private MaestroTutor mapear(ResultSet rs) throws SQLException {
        MaestroTutor maestro = new MaestroTutor();
        maestro.setId(rs.getInt("id_usuario"));
        maestro.setNombre(rs.getString("nombre"));
        maestro.setApellidos(rs.getString("apellidos"));
        maestro.setCorreo(rs.getString("correo"));
        maestro.setPasswordHash(rs.getString("password_hash"));
        maestro.setRol(RolUsuario.MAESTRO_TUTOR);
        maestro.setActivo(rs.getBoolean("activo"));
        maestro.setVerificado(rs.getBoolean("verificado"));
        Timestamp fechaRegistro = rs.getTimestamp("fecha_registro");
        if (fechaRegistro != null) {
            maestro.setFechaRegistro(fechaRegistro.toLocalDateTime());
        }

        maestro.setNumeroEmpleado(rs.getString("numero_empleado"));
        maestro.setDepartamento(rs.getString("departamento"));
        maestro.setEspecialidad(rs.getString("especialidad"));
        maestro.setTelefonoContacto(rs.getString("telefono_contacto"));
        return maestro;
    }
}
