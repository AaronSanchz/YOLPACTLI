package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.InteraccionChatbot;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InteraccionChatbotDAO implements CRUD<InteraccionChatbot> {

    @Override
    public void insertar(InteraccionChatbot i) {
        String sql = "INSERT INTO interaccion_chatbot (id_alumno, mensaje, respuesta, tipo_consulta) "
                + "VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, i.getIdAlumno());
            ps.setString(2, i.getMensaje());
            ps.setString(3, i.getRespuesta());
            ps.setString(4, i.getTipoConsulta());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) i.setIdInteraccion(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar interaccion con chatbot", e);
        }
    }

    @Override
    public void actualizar(InteraccionChatbot i) {
        // Se usa sobre todo para guardar la calificacion que da el alumno despues
        String sql = "UPDATE interaccion_chatbot SET respuesta = ?, calificacion = ? WHERE id_interaccion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, i.getRespuesta());
            if (i.getCalificacion() != null) {
                ps.setInt(2, i.getCalificacion());
            } else {
                ps.setNull(2, Types.TINYINT);
            }
            ps.setInt(3, i.getIdInteraccion());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar interaccion con chatbot", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM interaccion_chatbot WHERE id_interaccion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar interaccion con chatbot", e);
        }
    }

    @Override
    public InteraccionChatbot consultarPorId(int id) {
        String sql = "SELECT * FROM interaccion_chatbot WHERE id_interaccion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar interaccion con chatbot", e);
        }
        throw new UsuarioNoEncontradoException("No existe interaccion con id " + id);
    }

    public List<InteraccionChatbot> listarPorAlumno(int idAlumno) {
        List<InteraccionChatbot> resultado = new ArrayList<>();
        String sql = "SELECT * FROM interaccion_chatbot WHERE id_alumno = ? ORDER BY fecha_hora DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar interacciones del alumno", e);
        }
        return resultado;
    }

    private InteraccionChatbot mapear(ResultSet rs) throws SQLException {
        InteraccionChatbot i = new InteraccionChatbot();
        i.setIdInteraccion(rs.getInt("id_interaccion"));
        i.setIdAlumno(rs.getInt("id_alumno"));
        i.setMensaje(rs.getString("mensaje"));
        i.setRespuesta(rs.getString("respuesta"));
        i.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        i.setTipoConsulta(rs.getString("tipo_consulta"));
        int calificacion = rs.getInt("calificacion");
        i.setCalificacion(rs.wasNull() ? null : calificacion);
        return i;
    }
}
