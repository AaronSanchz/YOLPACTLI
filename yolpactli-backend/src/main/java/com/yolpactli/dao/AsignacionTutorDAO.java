package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.AsignacionTutor;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AsignacionTutorDAO implements CRUD<AsignacionTutor> {

    @Override
    public void insertar(AsignacionTutor asignacion) {
        String sql = "INSERT INTO asignacion_tutor (id_alumno, id_maestro, fecha_asignacion, "
                + "ciclo_escolar, activo) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, asignacion.getIdAlumno());
            ps.setInt(2, asignacion.getIdMaestro());
            ps.setDate(3, Date.valueOf(asignacion.getFechaAsignacion()));
            ps.setString(4, asignacion.getCicloEscolar());
            ps.setBoolean(5, asignacion.isActivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    asignacion.setIdAsignacion(rs.getInt(1));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar asignacion de tutor", e);
        }
    }

    @Override
    public void actualizar(AsignacionTutor asignacion) {
        String sql = "UPDATE asignacion_tutor SET id_maestro = ?, ciclo_escolar = ?, activo = ? "
                + "WHERE id_asignacion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, asignacion.getIdMaestro());
            ps.setString(2, asignacion.getCicloEscolar());
            ps.setBoolean(3, asignacion.isActivo());
            ps.setInt(4, asignacion.getIdAsignacion());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar asignacion de tutor", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM asignacion_tutor WHERE id_asignacion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar asignacion de tutor", e);
        }
    }

    @Override
    public AsignacionTutor consultarPorId(int id) {
        String sql = "SELECT * FROM asignacion_tutor WHERE id_asignacion = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar asignacion de tutor", e);
        }
        throw new UsuarioNoEncontradoException("No existe asignacion con id " + id);
    }

    /** Un alumno solo puede tener una asignacion activa (regla del UNIQUE en SQL). */
    public AsignacionTutor buscarPorAlumno(int idAlumno) {
        String sql = "SELECT * FROM asignacion_tutor WHERE id_alumno = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar asignacion por alumno", e);
        }
        return null;
    }

    public List<AsignacionTutor> listarPorMaestro(int idMaestro) {
        List<AsignacionTutor> resultado = new ArrayList<>();
        String sql = "SELECT * FROM asignacion_tutor WHERE id_maestro = ? AND activo = TRUE";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idMaestro);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar alumnos del maestro", e);
        }
        return resultado;
    }

    private AsignacionTutor mapear(ResultSet rs) throws SQLException {
        AsignacionTutor a = new AsignacionTutor();
        a.setIdAsignacion(rs.getInt("id_asignacion"));
        a.setIdAlumno(rs.getInt("id_alumno"));
        a.setIdMaestro(rs.getInt("id_maestro"));
        a.setFechaAsignacion(rs.getDate("fecha_asignacion").toLocalDate());
        a.setCicloEscolar(rs.getString("ciclo_escolar"));
        a.setActivo(rs.getBoolean("activo"));
        return a;
    }
}
