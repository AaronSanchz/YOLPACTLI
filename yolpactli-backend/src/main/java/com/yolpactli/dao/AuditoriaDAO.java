package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Auditoria;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * La auditoria normalmente solo se inserta y se consulta; no tiene
 * mucho sentido "actualizar" un registro de auditoria ya escrito,
 * pero se implementa por consistencia con la interfaz CRUD.
 */
public class AuditoriaDAO implements CRUD<Auditoria> {

    @Override
    public void insertar(Auditoria a) {
        String sql = "INSERT INTO auditoria (id_usuario, accion, tabla_afectada, descripcion, ip) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, a.getIdUsuario());
            ps.setString(2, a.getAccion());
            ps.setString(3, a.getTablaAfectada());
            ps.setString(4, a.getDescripcion());
            ps.setString(5, a.getIp());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) a.setIdAuditoria(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar registro de auditoria", e);
        }
    }

    @Override
    public void actualizar(Auditoria a) {
        String sql = "UPDATE auditoria SET descripcion = ? WHERE id_auditoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getDescripcion());
            ps.setInt(2, a.getIdAuditoria());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar registro de auditoria", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM auditoria WHERE id_auditoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar registro de auditoria", e);
        }
    }

    @Override
    public Auditoria consultarPorId(int id) {
        String sql = "SELECT * FROM auditoria WHERE id_auditoria = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar registro de auditoria", e);
        }
        throw new UsuarioNoEncontradoException("No existe registro de auditoria con id " + id);
    }

    public List<Auditoria> listarPorUsuario(int idUsuario) {
        List<Auditoria> resultado = new ArrayList<>();
        String sql = "SELECT * FROM auditoria WHERE id_usuario = ? ORDER BY fecha_hora DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar auditoria del usuario", e);
        }
        return resultado;
    }

    private Auditoria mapear(ResultSet rs) throws SQLException {
        Auditoria a = new Auditoria();
        a.setIdAuditoria(rs.getInt("id_auditoria"));
        a.setIdUsuario(rs.getInt("id_usuario"));
        a.setAccion(rs.getString("accion"));
        a.setTablaAfectada(rs.getString("tabla_afectada"));
        a.setDescripcion(rs.getString("descripcion"));
        a.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        a.setIp(rs.getString("ip"));
        return a;
    }
}
