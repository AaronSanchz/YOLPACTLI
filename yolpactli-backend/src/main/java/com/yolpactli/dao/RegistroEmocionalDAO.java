package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.RegistroEmocional;
import com.yolpactli.modelo.enums.Animo;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroEmocionalDAO implements CRUD<RegistroEmocional> {

    @Override
    public void insertar(RegistroEmocional r) {
        String sql = "INSERT INTO registro_emocional (id_alumno, animo, estres, ansiedad, "
                + "motivacion, energia) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, r.getIdAlumno());
            ps.setString(2, r.getAnimo().name().toLowerCase());
            ps.setInt(3, r.getEstres());
            ps.setInt(4, r.getAnsiedad());
            ps.setInt(5, r.getMotivacion());
            ps.setInt(6, r.getEnergia());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) r.setIdRegistro(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar registro emocional", e);
        }
    }

    @Override
    public void actualizar(RegistroEmocional r) {
        String sql = "UPDATE registro_emocional SET animo = ?, estres = ?, ansiedad = ?, "
                + "motivacion = ?, energia = ? WHERE id_registro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, r.getAnimo().name().toLowerCase());
            ps.setInt(2, r.getEstres());
            ps.setInt(3, r.getAnsiedad());
            ps.setInt(4, r.getMotivacion());
            ps.setInt(5, r.getEnergia());
            ps.setInt(6, r.getIdRegistro());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar registro emocional", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM registro_emocional WHERE id_registro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar registro emocional", e);
        }
    }

    @Override
    public RegistroEmocional consultarPorId(int id) {
        String sql = "SELECT * FROM registro_emocional WHERE id_registro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar registro emocional", e);
        }
        throw new UsuarioNoEncontradoException("No existe registro emocional con id " + id);
    }

    public List<RegistroEmocional> listarPorAlumno(int idAlumno) {
        List<RegistroEmocional> resultado = new ArrayList<>();
        String sql = "SELECT * FROM registro_emocional WHERE id_alumno = ? ORDER BY fecha_hora DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar registros emocionales", e);
        }
        return resultado;
    }

    private RegistroEmocional mapear(ResultSet rs) throws SQLException {
        RegistroEmocional r = new RegistroEmocional();
        r.setIdRegistro(rs.getInt("id_registro"));
        r.setIdAlumno(rs.getInt("id_alumno"));
        r.setAnimo(Animo.valueOf(rs.getString("animo").toUpperCase()));
        r.setEstres(rs.getInt("estres"));
        r.setAnsiedad(rs.getInt("ansiedad"));
        r.setMotivacion(rs.getInt("motivacion"));
        r.setEnergia(rs.getInt("energia"));
        r.setFechaHora(rs.getTimestamp("fecha_hora").toLocalDateTime());
        return r;
    }
}
