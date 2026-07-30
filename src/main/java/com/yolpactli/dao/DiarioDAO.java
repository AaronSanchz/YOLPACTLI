package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Diario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Privado: segun la regla de negocio, el MaestroTutor NUNCA debe
 * tener acceso a este DAO desde la capa de servicio/controlador.
 */
public class DiarioDAO implements CRUD<Diario> {

    private final DiarioAdjuntoDAO adjuntoDAO = new DiarioAdjuntoDAO();

    @Override
    public void insertar(Diario diario) {
        String sql = "INSERT INTO diario (id_alumno, texto, notas_rapidas) VALUES (?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, diario.getIdAlumno());
            ps.setString(2, diario.getTexto());
            ps.setString(3, diario.getNotasRapidas());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) diario.setIdEntrada(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar entrada de diario", e);
        }
        // Los adjuntos (si ya venian en el objeto) se guardan aparte, uno por uno
        for (var adjunto : diario.getAdjuntos()) {
            adjunto.setIdEntrada(diario.getIdEntrada());
            adjuntoDAO.insertar(adjunto);
        }
    }

    @Override
    public void actualizar(Diario diario) {
        String sql = "UPDATE diario SET texto = ?, notas_rapidas = ? WHERE id_entrada = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, diario.getTexto());
            ps.setString(2, diario.getNotasRapidas());
            ps.setInt(3, diario.getIdEntrada());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar entrada de diario", e);
        }
    }

    @Override
    public void eliminar(int id) {
        // ON DELETE CASCADE en diario_adjunto borra tambien los adjuntos
        String sql = "DELETE FROM diario WHERE id_entrada = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar entrada de diario", e);
        }
    }

    @Override
    public Diario consultarPorId(int id) {
        String sql = "SELECT * FROM diario WHERE id_entrada = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Diario diario = mapear(rs);
                    diario.setAdjuntos(adjuntoDAO.listarPorEntrada(diario.getIdEntrada()));
                    return diario;
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar entrada de diario", e);
        }
        throw new UsuarioNoEncontradoException("No existe entrada de diario con id " + id);
    }

    public List<Diario> listarPorAlumno(int idAlumno) {
        List<Diario> resultado = new ArrayList<>();
        String sql = "SELECT * FROM diario WHERE id_alumno = ? ORDER BY fecha_hora DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Diario diario = mapear(rs);
                    diario.setAdjuntos(adjuntoDAO.listarPorEntrada(diario.getIdEntrada()));
                    resultado.add(diario);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar entradas de diario", e);
        }
        return resultado;
    }

    private Diario mapear(ResultSet rs) throws SQLException {
        Diario d = new Diario();
        d.setIdEntrada(rs.getInt("id_entrada"));
        d.setIdAlumno(rs.getInt("id_alumno"));
        d.setTexto(rs.getString("texto"));
        d.setNotasRapidas(rs.getString("notas_rapidas"));
        d.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        return d;
    }
}
