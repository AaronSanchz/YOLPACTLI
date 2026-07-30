package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Recordatorio;
import com.yolpactli.modelo.enums.FrecuenciaRecordatorio;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecordatorioDAO implements CRUD<Recordatorio> {

    @Override
    public void insertar(Recordatorio r) {
        String sql = "INSERT INTO recordatorio (id_alumno, titulo, fecha_hora, frecuencia, activo) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getIdAlumno());
            ps.setString(2, r.getTitulo());
            ps.setTimestamp(3, Timestamp.valueOf(r.getFechaHora()));
            ps.setString(4, r.getFrecuencia().name().toLowerCase());
            ps.setBoolean(5, r.isActivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setIdRecordatorio(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar recordatorio", e);
        }
    }

    @Override
    public void actualizar(Recordatorio r) {
        String sql = "UPDATE recordatorio SET titulo = ?, fecha_hora = ?, frecuencia = ?, "
                + "activo = ? WHERE id_recordatorio = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getTitulo());
            ps.setTimestamp(2, Timestamp.valueOf(r.getFechaHora()));
            ps.setString(3, r.getFrecuencia().name().toLowerCase());
            ps.setBoolean(4, r.isActivo());
            ps.setInt(5, r.getIdRecordatorio());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar recordatorio", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM recordatorio WHERE id_recordatorio = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar recordatorio", e);
        }
    }

    @Override
    public Recordatorio consultarPorId(int id) {
        String sql = "SELECT * FROM recordatorio WHERE id_recordatorio = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar recordatorio", e);
        }
        throw new UsuarioNoEncontradoException("No existe recordatorio con id " + id);
    }

    public List<Recordatorio> listarPorAlumno(int idAlumno) {
        List<Recordatorio> resultado = new ArrayList<>();
        String sql = "SELECT * FROM recordatorio WHERE id_alumno = ? AND activo = TRUE "
                + "ORDER BY fecha_hora";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar recordatorios del alumno", e);
        }
        return resultado;
    }

    private Recordatorio mapear(ResultSet rs) throws SQLException {
        Recordatorio r = new Recordatorio();
        r.setIdRecordatorio(rs.getInt("id_recordatorio"));
        r.setIdAlumno(rs.getInt("id_alumno"));
        r.setTitulo(rs.getString("titulo"));
        r.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        r.setFrecuencia(FrecuenciaRecordatorio.valueOf(rs.getString("frecuencia").toUpperCase()));
        r.setActivo(rs.getBoolean("activo"));
        return r;
    }
}
