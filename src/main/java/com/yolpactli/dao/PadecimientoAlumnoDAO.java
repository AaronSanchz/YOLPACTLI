package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.PadecimientoAlumno;
import com.yolpactli.modelo.enums.EstadoPadecimiento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PadecimientoAlumnoDAO implements CRUD<PadecimientoAlumno> {

    @Override
    public void insertar(PadecimientoAlumno p) {
        String sql = "INSERT INTO padecimiento_alumno (id_alumno, id_padecimiento, fecha_diagnostico, "
                + "estado_padecimiento, observaciones, institucion_expide, doc_certificado_url) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getIdAlumno());
            ps.setInt(2, p.getIdPadecimiento());
            ps.setDate(3, Date.valueOf(p.getFechaDiagnostico()));
            ps.setString(4, p.getEstadoPadecimiento().name().toLowerCase());
            ps.setString(5, p.getObservaciones());
            ps.setString(6, p.getInstitucionExpide());
            ps.setString(7, p.getDocCertificadoUrl());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setIdRegistro(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar padecimiento de alumno", e);
        }
    }

    @Override
    public void actualizar(PadecimientoAlumno p) {
        String sql = "UPDATE padecimiento_alumno SET estado_padecimiento = ?, observaciones = ?, "
                + "institucion_expide = ?, doc_certificado_url = ? WHERE id_registro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getEstadoPadecimiento().name().toLowerCase());
            ps.setString(2, p.getObservaciones());
            ps.setString(3, p.getInstitucionExpide());
            ps.setString(4, p.getDocCertificadoUrl());
            ps.setInt(5, p.getIdRegistro());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar padecimiento de alumno", e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM padecimiento_alumno WHERE id_registro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar padecimiento de alumno", e);
        }
    }

    @Override
    public PadecimientoAlumno consultarPorId(int id) {
        String sql = "SELECT * FROM padecimiento_alumno WHERE id_registro = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar padecimiento de alumno", e);
        }
        throw new UsuarioNoEncontradoException("No existe registro con id " + id);
    }

    public List<PadecimientoAlumno> listarPorAlumno(int idAlumno) {
        List<PadecimientoAlumno> resultado = new ArrayList<>();
        String sql = "SELECT * FROM padecimiento_alumno WHERE id_alumno = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idAlumno);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar padecimientos del alumno", e);
        }
        return resultado;
    }

    private PadecimientoAlumno mapear(ResultSet rs) throws SQLException {
        PadecimientoAlumno p = new PadecimientoAlumno();
        p.setIdRegistro(rs.getInt("id_registro"));
        p.setIdAlumno(rs.getInt("id_alumno"));
        p.setIdPadecimiento(rs.getInt("id_padecimiento"));
        p.setFechaDiagnostico(rs.getDate("fecha_diagnostico").toLocalDate());
        p.setFechaRegistro(rs.getTimestamp("fecha_registro").toLocalDateTime());
        p.setEstadoPadecimiento(EstadoPadecimiento.valueOf(rs.getString("estado_padecimiento").toUpperCase()));
        p.setObservaciones(rs.getString("observaciones"));
        p.setInstitucionExpide(rs.getString("institucion_expide"));
        p.setDocCertificadoUrl(rs.getString("doc_certificado_url"));
        Timestamp docFecha = rs.getTimestamp("doc_fecha_subida");
        if (docFecha != null) {
            p.setDocFechaSubida(docFecha.toLocalDateTime());
        }
        return p;
    }
}
