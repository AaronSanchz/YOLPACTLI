package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.DiarioAdjunto;
import com.yolpactli.modelo.enums.TipoAdjunto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DiarioAdjuntoDAO implements CRUD<DiarioAdjunto> {

    @Override
    public void insertar(DiarioAdjunto adjunto) {
        String sql = "INSERT INTO diario_adjunto (id_entrada, tipo, url_archivo) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, adjunto.getIdEntrada());
            ps.setString(2, adjunto.getTipo().name().toLowerCase());
            ps.setString(3, adjunto.getUrlArchivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) adjunto.setIdAdjunto(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar adjunto de diario", e);
        }
    }

    @Override
    public void actualizar(DiarioAdjunto adjunto) {
        String sql = "UPDATE diario_adjunto SET tipo = ?, url_archivo = ? WHERE id_adjunto = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, adjunto.getTipo().name().toLowerCase());
            ps.setString(2, adjunto.getUrlArchivo());
            ps.setInt(3, adjunto.getIdAdjunto());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar adjunto de diario", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM diario_adjunto WHERE id_adjunto = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar adjunto de diario", e);
        }
    }

    @Override
    public DiarioAdjunto consultarPorId(int id) {
        String sql = "SELECT * FROM diario_adjunto WHERE id_adjunto = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar adjunto de diario", e);
        }
        throw new UsuarioNoEncontradoException("No existe adjunto con id " + id);
    }

    public List<DiarioAdjunto> listarPorEntrada(int idEntrada) {
        List<DiarioAdjunto> resultado = new ArrayList<>();
        String sql = "SELECT * FROM diario_adjunto WHERE id_entrada = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idEntrada);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar adjuntos de la entrada", e);
        }
        return resultado;
    }

    private DiarioAdjunto mapear(ResultSet rs) throws SQLException {
        DiarioAdjunto a = new DiarioAdjunto();
        a.setIdAdjunto(rs.getInt("id_adjunto"));
        a.setIdEntrada(rs.getInt("id_entrada"));
        a.setTipo(TipoAdjunto.valueOf(rs.getString("tipo").toUpperCase()));
        a.setUrlArchivo(rs.getString("url_archivo"));
        a.setFechaSubida(rs.getTimestamp("fecha_subida").toLocalDateTime());
        return a;
    }
}
