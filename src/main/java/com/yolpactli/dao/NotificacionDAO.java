package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Notificacion;
import com.yolpactli.modelo.enums.TipoNotificacion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class NotificacionDAO implements CRUD<Notificacion> {

    @Override
    public void insertar(Notificacion n) {
        String sql = "INSERT INTO notificacion (id_alumno, titulo, mensaje, tipo_notificacion, leida) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, n.getIdAlumno());
            ps.setString(2, n.getTitulo());
            ps.setString(3, n.getMensaje());
            ps.setString(4, n.getTipoNotificacion().name().toLowerCase());
            ps.setBoolean(5, n.isLeida());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) n.setIdNotificacion(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar notificacion", e);
        }
    }

    @Override
    public void actualizar(Notificacion n) {
        String sql = "UPDATE notificacion SET leida = ? WHERE id_notificacion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, n.isLeida());
            ps.setInt(2, n.getIdNotificacion());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar notificacion", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM notificacion WHERE id_notificacion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar notificacion", e);
        }
    }

    @Override
    public Notificacion consultarPorId(int id) {
        String sql = "SELECT * FROM notificacion WHERE id_notificacion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar notificacion", e);
        }
        throw new UsuarioNoEncontradoException("No existe notificacion con id " + id);
    }

    public List<Notificacion> listarNoLeidas(int idAlumno) {
        List<Notificacion> resultado = new ArrayList<>();
        String sql = "SELECT * FROM notificacion WHERE id_alumno = ? AND leida = FALSE "
                + "ORDER BY fecha_hora DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar notificaciones no leidas", e);
        }
        return resultado;
    }

    private Notificacion mapear(ResultSet rs) throws SQLException {
        Notificacion n = new Notificacion();
        n.setIdNotificacion(rs.getInt("id_notificacion"));
        n.setIdAlumno(rs.getInt("id_alumno"));
        n.setTitulo(rs.getString("titulo"));
        n.setMensaje(rs.getString("mensaje"));
        n.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        n.setTipoNotificacion(TipoNotificacion.valueOf(rs.getString("tipo_notificacion").toUpperCase()));
        n.setLeida(rs.getBoolean("leida"));
        return n;
    }
}
