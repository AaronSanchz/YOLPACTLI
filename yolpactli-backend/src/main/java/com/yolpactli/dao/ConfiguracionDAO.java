package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Configuracion;

import java.sql.*;

public class ConfiguracionDAO implements CRUD<Configuracion> {

    @Override
    public void insertar(Configuracion c) {
        String sql = "INSERT INTO configuracion (id_alumno, idioma, notificaciones_push, "
                + "horario_silencio_inicio, horario_silencio_fin, consentimiento_tutor_maestro, "
                + "consentimiento_padecimientos_tutor, terminos_aceptados) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, c.getIdAlumno());
            ps.setString(2, c.getIdioma());
            ps.setBoolean(3, c.isNotificacionesPush());
            ps.setTime(4, c.getHorarioSilencioInicio() != null ? Time.valueOf(c.getHorarioSilencioInicio()) : null);
            ps.setTime(5, c.getHorarioSilencioFin() != null ? Time.valueOf(c.getHorarioSilencioFin()) : null);
            ps.setBoolean(6, c.isConsentimientoTutorMaestro());
            ps.setBoolean(7, c.isConsentimientoPadecimientosTutor());
            ps.setBoolean(8, c.isTerminosAceptados());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) c.setIdConfig(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar configuracion", e);
        }
    }

    @Override
    public void actualizar(Configuracion c) {
        String sql = "UPDATE configuracion SET idioma = ?, notificaciones_push = ?, "
                + "horario_silencio_inicio = ?, horario_silencio_fin = ?, "
                + "consentimiento_tutor_maestro = ?, consentimiento_padecimientos_tutor = ?, "
                + "terminos_aceptados = ? WHERE id_alumno = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, c.getIdioma());
            ps.setBoolean(2, c.isNotificacionesPush());
            ps.setTime(3, c.getHorarioSilencioInicio() != null ? Time.valueOf(c.getHorarioSilencioInicio()) : null);
            ps.setTime(4, c.getHorarioSilencioFin() != null ? Time.valueOf(c.getHorarioSilencioFin()) : null);
            ps.setBoolean(5, c.isConsentimientoTutorMaestro());
            ps.setBoolean(6, c.isConsentimientoPadecimientosTutor());
            ps.setBoolean(7, c.isTerminosAceptados());
            ps.setInt(8, c.getIdAlumno());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar configuracion", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM configuracion WHERE id_config = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar configuracion", e);
        }
    }

    @Override
    public Configuracion consultarPorId(int id) {
        String sql = "SELECT * FROM configuracion WHERE id_config = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar configuracion", e);
        }
        throw new UsuarioNoEncontradoException("No existe configuracion con id " + id);
    }

    /** Configuracion es 1:1 con Alumno, asi que esta busqueda es la mas usada. */
    public Configuracion buscarPorAlumno(int idAlumno) {
        String sql = "SELECT * FROM configuracion WHERE id_alumno = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar configuracion del alumno", e);
        }
        return null;
    }

    private Configuracion mapear(ResultSet rs) throws SQLException {
        Configuracion c = new Configuracion();
        c.setIdConfig(rs.getInt("id_config"));
        c.setIdAlumno(rs.getInt("id_alumno"));
        c.setIdioma(rs.getString("idioma"));
        c.setNotificacionesPush(rs.getBoolean("notificaciones_push"));
        Time inicio = rs.getTime("horario_silencio_inicio");
        if (inicio != null) c.setHorarioSilencioInicio(inicio.toLocalTime());
        Time fin = rs.getTime("horario_silencio_fin");
        if (fin != null) c.setHorarioSilencioFin(fin.toLocalTime());
        c.setConsentimientoTutorMaestro(rs.getBoolean("consentimiento_tutor_maestro"));
        c.setConsentimientoPadecimientosTutor(rs.getBoolean("consentimiento_padecimientos_tutor"));
        c.setTerminosAceptados(rs.getBoolean("terminos_aceptados"));
        return c;
    }
}
