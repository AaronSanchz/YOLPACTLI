package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Recurso;
import com.yolpactli.modelo.enums.TipoRecurso;
import com.yolpactli.modelo.enums.Visibilidad;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RecursoDAO implements CRUD<Recurso> {

    @Override
    public void insertar(Recurso r) {
        String sql = "INSERT INTO recurso (id_administrador, titulo, tipo_recurso, url, "
                + "descripcion, categoria, visibilidad) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getIdAdministrador());
            ps.setString(2, r.getTitulo());
            ps.setString(3, r.getTipoRecurso().name().toLowerCase());
            ps.setString(4, r.getUrl());
            ps.setString(5, r.getDescripcion());
            ps.setString(6, r.getCategoria());
            ps.setString(7, r.getVisibilidad().name().toLowerCase());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setIdRecurso(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar recurso", e);
        }
    }

    @Override
    public void actualizar(Recurso r) {
        String sql = "UPDATE recurso SET titulo = ?, url = ?, descripcion = ?, categoria = ?, "
                + "visibilidad = ? WHERE id_recurso = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getTitulo());
            ps.setString(2, r.getUrl());
            ps.setString(3, r.getDescripcion());
            ps.setString(4, r.getCategoria());
            ps.setString(5, r.getVisibilidad().name().toLowerCase());
            ps.setInt(6, r.getIdRecurso());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar recurso", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM recurso WHERE id_recurso = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar recurso", e);
        }
    }

    @Override
    public Recurso consultarPorId(int id) {
        String sql = "SELECT * FROM recurso WHERE id_recurso = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar recurso", e);
        }
        throw new UsuarioNoEncontradoException("No existe recurso con id " + id);
    }

    public List<Recurso> listarPublicos() {
        List<Recurso> resultado = new ArrayList<>();
        String sql = "SELECT * FROM recurso WHERE visibilidad = 'publica' ORDER BY fecha_publicacion DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar recursos publicos", e);
        }
        return resultado;
    }

    private Recurso mapear(ResultSet rs) throws SQLException {
        Recurso r = new Recurso();
        r.setIdRecurso(rs.getInt("id_recurso"));
        r.setIdAdministrador(rs.getInt("id_administrador"));
        r.setTitulo(rs.getString("titulo"));
        r.setTipoRecurso(TipoRecurso.valueOf(rs.getString("tipo_recurso").toUpperCase()));
        r.setUrl(rs.getString("url"));
        r.setDescripcion(rs.getString("descripcion"));
        r.setCategoria(rs.getString("categoria"));
        r.setFechaPublicacion(rs.getTimestamp("fecha_publicacion").toLocalDateTime());
        r.setVisibilidad(Visibilidad.valueOf(rs.getString("visibilidad").toUpperCase()));
        return r;
    }
}
