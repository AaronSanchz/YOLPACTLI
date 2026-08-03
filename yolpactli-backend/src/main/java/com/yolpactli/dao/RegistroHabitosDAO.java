package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.RegistroHabitos;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RegistroHabitosDAO implements CRUD<RegistroHabitos> {

    @Override
    public void insertar(RegistroHabitos h) {
        String sql = "INSERT INTO registro_habitos (id_alumno, horas_sueno, agua_litros, "
                + "actividad_fisica_min, estudio_min, pantallas_horas, comidas, cafeina, fecha) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, h.getIdAlumno());
            ps.setDouble(2, h.getHorasSueno());
            ps.setDouble(3, h.getAguaLitros());
            ps.setInt(4, h.getActividadFisicaMin());
            ps.setInt(5, h.getEstudioMin());
            ps.setDouble(6, h.getPantallasHoras());
            ps.setInt(7, h.getComidas());
            ps.setBoolean(8, h.isCafeina());
            ps.setDate(9, Date.valueOf(h.getFecha()));
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) h.setIdHabito(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar registro de habitos", e);
        }
    }

    @Override
    public void actualizar(RegistroHabitos h) {
        String sql = "UPDATE registro_habitos SET horas_sueno = ?, agua_litros = ?, "
                + "actividad_fisica_min = ?, estudio_min = ?, pantallas_horas = ?, comidas = ?, "
                + "cafeina = ? WHERE id_habito = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, h.getHorasSueno());
            ps.setDouble(2, h.getAguaLitros());
            ps.setInt(3, h.getActividadFisicaMin());
            ps.setInt(4, h.getEstudioMin());
            ps.setDouble(5, h.getPantallasHoras());
            ps.setInt(6, h.getComidas());
            ps.setBoolean(7, h.isCafeina());
            ps.setInt(8, h.getIdHabito());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar registro de habitos", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM registro_habitos WHERE id_habito = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar registro de habitos", e);
        }
    }

    @Override
    public RegistroHabitos consultarPorId(int id) {
        String sql = "SELECT * FROM registro_habitos WHERE id_habito = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar registro de habitos", e);
        }
        throw new UsuarioNoEncontradoException("No existe registro de habitos con id " + id);
    }

    /** Util para saber si ya se registro el habito del dia (UNIQUE alumno+fecha en SQL). */
    public RegistroHabitos buscarPorAlumnoYFecha(int idAlumno, java.time.LocalDate fecha) {
        String sql = "SELECT * FROM registro_habitos WHERE id_alumno = ? AND fecha = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            ps.setDate(2, Date.valueOf(fecha));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar registro de habitos por fecha", e);
        }
        return null;
    }

    public List<RegistroHabitos> listarPorAlumno(int idAlumno) {
        List<RegistroHabitos> resultado = new ArrayList<>();
        String sql = "SELECT * FROM registro_habitos WHERE id_alumno = ? ORDER BY fecha DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar registros de habitos", e);
        }
        return resultado;
    }

    private RegistroHabitos mapear(ResultSet rs) throws SQLException {
        RegistroHabitos h = new RegistroHabitos();
        h.setIdHabito(rs.getInt("id_habito"));
        h.setIdAlumno(rs.getInt("id_alumno"));
        h.setHorasSueno(rs.getDouble("horas_sueno"));
        h.setAguaLitros(rs.getDouble("agua_litros"));
        h.setActividadFisicaMin(rs.getInt("actividad_fisica_min"));
        h.setEstudioMin(rs.getInt("estudio_min"));
        h.setPantallasHoras(rs.getDouble("pantallas_horas"));
        h.setComidas(rs.getInt("comidas"));
        h.setCafeina(rs.getBoolean("cafeina"));
        h.setFecha(rs.getDate("fecha").toLocalDate());
        return h;
    }
}
