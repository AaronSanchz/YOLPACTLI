package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Objetivo;
import com.yolpactli.modelo.enums.CategoriaObjetivo;
import com.yolpactli.modelo.enums.EstadoObjetivo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ObjetivoDAO implements CRUD<Objetivo> {

    @Override
    public void insertar(Objetivo o) {
        String sql = "INSERT INTO objetivo (id_alumno, titulo, descripcion, fecha_inicio, "
                + "fecha_limite, estado, categoria) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, o.getIdAlumno());
            ps.setString(2, o.getTitulo());
            ps.setString(3, o.getDescripcion());
            ps.setDate(4, Date.valueOf(o.getFechaInicio()));
            ps.setDate(5, o.getFechaLimite() != null ? Date.valueOf(o.getFechaLimite()) : null);
            ps.setString(6, o.getEstado().name().toLowerCase());
            ps.setString(7, o.getCategoria().name().toLowerCase());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) o.setIdObjetivo(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar objetivo", e);
        }
    }

    @Override
    public void actualizar(Objetivo o) {
        String sql = "UPDATE objetivo SET titulo = ?, descripcion = ?, fecha_limite = ?, "
                + "estado = ? WHERE id_objetivo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, o.getTitulo());
            ps.setString(2, o.getDescripcion());
            ps.setDate(3, o.getFechaLimite() != null ? Date.valueOf(o.getFechaLimite()) : null);
            ps.setString(4, o.getEstado().name().toLowerCase());
            ps.setInt(5, o.getIdObjetivo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar objetivo", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM objetivo WHERE id_objetivo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar objetivo", e);
        }
    }

    @Override
    public Objetivo consultarPorId(int id) {
        String sql = "SELECT * FROM objetivo WHERE id_objetivo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar objetivo", e);
        }
        throw new UsuarioNoEncontradoException("No existe objetivo con id " + id);
    }

    public List<Objetivo> listarPorAlumno(int idAlumno) {
        List<Objetivo> resultado = new ArrayList<>();
        String sql = "SELECT * FROM objetivo WHERE id_alumno = ? ORDER BY fecha_inicio DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar objetivos del alumno", e);
        }
        return resultado;
    }

    private Objetivo mapear(ResultSet rs) throws SQLException {
        Objetivo o = new Objetivo();
        o.setIdObjetivo(rs.getInt("id_objetivo"));
        o.setIdAlumno(rs.getInt("id_alumno"));
        o.setTitulo(rs.getString("titulo"));
        o.setDescripcion(rs.getString("descripcion"));
        o.setFechaInicio(rs.getDate("fecha_inicio").toLocalDate());
        Date fechaLimite = rs.getDate("fecha_limite");
        if (fechaLimite != null) {
            o.setFechaLimite(fechaLimite.toLocalDate());
        }
        o.setEstado(EstadoObjetivo.valueOf(rs.getString("estado").toUpperCase()));
        o.setCategoria(CategoriaObjetivo.valueOf(rs.getString("categoria").toUpperCase()));
        return o;
    }
}
