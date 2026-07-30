package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Usuario;
import com.yolpactli.modelo.enums.RolUsuario;

import java.sql.*;
import java.time.LocalDateTime;

/**
 * DAO de la tabla "usuario". Se usa directamente para Administrador
 * (que no tiene tabla propia) y como apoyo de AlumnoDAO / MaestroTutorDAO,
 * que necesitan escribir primero en "usuario" antes que en su propia tabla.
 */
public class UsuarioDAO implements CRUD<Usuario> {

    @Override
    public void insertar(Usuario usuario) {
        try (Connection conn = ConexionBD.obtenerConexion()) {
            int id = insertarConConexion(usuario, conn);
            usuario.setId(id);
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar usuario", e);
        }
    }

    /**
     * Version reutilizable por AlumnoDAO/MaestroTutorDAO, que necesitan
     * hacer el INSERT en "usuario" dentro de la MISMA transaccion que
     * el INSERT en su propia tabla (alumno / maestro_tutor).
     */
    public int insertarConConexion(Usuario usuario, Connection conn) throws SQLException {
        String sql = "INSERT INTO usuario (nombre, apellidos, correo, password_hash, rol, activo, verificado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellidos());
            ps.setString(3, usuario.getCorreo());
            ps.setString(4, usuario.getPasswordHash());
            ps.setString(5, usuario.getRol().name().toLowerCase());
            ps.setBoolean(6, usuario.isActivo());
            ps.setBoolean(7, usuario.isVerificado());
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        throw new PersistenciaException("No se genero un id para el nuevo usuario", null);
    }

    @Override
    public void actualizar(Usuario usuario) {
        String sql = "UPDATE usuario SET nombre = ?, apellidos = ?, correo = ?, activo = ?, verificado = ? "
                + "WHERE id_usuario = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, usuario.getNombre());
            ps.setString(2, usuario.getApellidos());
            ps.setString(3, usuario.getCorreo());
            ps.setBoolean(4, usuario.isActivo());
            ps.setBoolean(5, usuario.isVerificado());
            ps.setInt(6, usuario.getId());
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new UsuarioNoEncontradoException("No existe usuario con id " + usuario.getId());
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar usuario", e);
        }
    }

    /** Actualiza el password_hash por separado (cambio de contrasena). */
    public void actualizarPassword(int idUsuario, String nuevoPasswordHash) {
        String sql = "UPDATE usuario SET password_hash = ? WHERE id_usuario = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nuevoPasswordHash);
            ps.setInt(2, idUsuario);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar password", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM usuario WHERE id_usuario = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int filas = ps.executeUpdate();
            if (filas == 0) {
                throw new UsuarioNoEncontradoException("No existe usuario con id " + id);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar usuario", e);
        }
    }

    @Override
    public Usuario consultarPorId(int id) {
        String sql = "SELECT * FROM usuario WHERE id_usuario = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar usuario", e);
        }
        throw new UsuarioNoEncontradoException("No existe usuario con id " + id);
    }

    /** Usado por el login: busca por correo, sin filtrar por rol. */
    public Usuario consultarPorCorreo(String correo) {
        String sql = "SELECT * FROM usuario WHERE correo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, correo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar usuario por correo", e);
        }
        return null;
    }

    Usuario mapear(ResultSet rs) throws SQLException {
        Usuario usuario = new Usuario();
        usuario.setId(rs.getInt("id_usuario"));
        usuario.setNombre(rs.getString("nombre"));
        usuario.setApellidos(rs.getString("apellidos"));
        usuario.setCorreo(rs.getString("correo"));
        usuario.setPasswordHash(rs.getString("password_hash"));
        usuario.setRol(RolUsuario.valueOf(rs.getString("rol").toUpperCase()));
        usuario.setActivo(rs.getBoolean("activo"));
        usuario.setVerificado(rs.getBoolean("verificado"));
        Timestamp fechaRegistro = rs.getTimestamp("fecha_registro");
        if (fechaRegistro != null) {
            usuario.setFechaRegistro(fechaRegistro.toLocalDateTime());
        }
        return usuario;
    }
}
