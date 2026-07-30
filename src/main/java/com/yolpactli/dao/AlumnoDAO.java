package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.Alumno;
import com.yolpactli.modelo.enums.RolUsuario;

import java.sql.*;

/**
 * DAO de "alumno". Como la fila de alumno depende de que exista
 * primero una fila en "usuario" (PK = FK), insertar/eliminar se
 * hacen dentro de una transaccion (autoCommit = false).
 */
public class AlumnoDAO implements CRUD<Alumno> {

    private final UsuarioDAO usuarioDAO = new UsuarioDAO();

    @Override
    public void insertar(Alumno alumno) {
        alumno.setRol(RolUsuario.ALUMNO);
        String sql = "INSERT INTO alumno (id_alumno, matricula, carrera, cuatrimestre, edad, genero, "
                + "contacto_emergencia, tipo_sangre) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion()) {
            conn.setAutoCommit(false);
            try {
                int idGenerado = usuarioDAO.insertarConConexion(alumno, conn);
                alumno.setId(idGenerado);

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, idGenerado);
                    ps.setString(2, alumno.getMatricula());
                    ps.setString(3, alumno.getCarrera());
                    ps.setInt(4, alumno.getCuatrimestre());
                    ps.setInt(5, alumno.getEdad());
                    ps.setString(6, alumno.getGenero());
                    ps.setString(7, alumno.getContactoEmergencia());
                    ps.setString(8, alumno.getTipoSangre());
                    ps.executeUpdate();
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            } finally {
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar alumno", e);
        }
    }

    @Override
    public void actualizar(Alumno alumno) {
        usuarioDAO.actualizar(alumno);

        String sql = "UPDATE alumno SET matricula = ?, carrera = ?, cuatrimestre = ?, edad = ?, "
                + "genero = ?, contacto_emergencia = ?, tipo_sangre = ? WHERE id_alumno = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, alumno.getMatricula());
            ps.setString(2, alumno.getCarrera());
            ps.setInt(3, alumno.getCuatrimestre());
            ps.setInt(4, alumno.getEdad());
            ps.setString(5, alumno.getGenero());
            ps.setString(6, alumno.getContactoEmergencia());
            ps.setString(7, alumno.getTipoSangre());
            ps.setInt(8, alumno.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar alumno", e);
        }
    }

    @Override
    public void eliminar(int id) {
        // ON DELETE CASCADE en la FK borra tambien la fila de "alumno"
        usuarioDAO.eliminar(id);
    }

    @Override
    public Alumno consultarPorId(int id) {
        String sql = "SELECT u.*, a.matricula, a.carrera, a.cuatrimestre, a.edad, a.genero, "
                + "a.contacto_emergencia, a.tipo_sangre "
                + "FROM usuario u JOIN alumno a ON u.id_usuario = a.id_alumno "
                + "WHERE u.id_usuario = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar alumno", e);
        }
        throw new UsuarioNoEncontradoException("No existe alumno con id " + id);
    }

    public Alumno buscarPorMatricula(String matricula) {
        String sql = "SELECT u.*, a.matricula, a.carrera, a.cuatrimestre, a.edad, a.genero, "
                + "a.contacto_emergencia, a.tipo_sangre "
                + "FROM usuario u JOIN alumno a ON u.id_usuario = a.id_alumno "
                + "WHERE a.matricula = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, matricula);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapear(rs);
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al buscar alumno por matricula", e);
        }
        return null;
    }

    private Alumno mapear(ResultSet rs) throws SQLException {
        Alumno alumno = new Alumno();
        // Campos heredados de usuario (reutilizamos el mapeo de UsuarioDAO
        // copiando los valores porque Alumno ya trae sus propios setters heredados)
        alumno.setId(rs.getInt("id_usuario"));
        alumno.setNombre(rs.getString("nombre"));
        alumno.setApellidos(rs.getString("apellidos"));
        alumno.setCorreo(rs.getString("correo"));
        alumno.setPasswordHash(rs.getString("password_hash"));
        alumno.setRol(RolUsuario.ALUMNO);
        alumno.setActivo(rs.getBoolean("activo"));
        alumno.setVerificado(rs.getBoolean("verificado"));
        Timestamp fechaRegistro = rs.getTimestamp("fecha_registro");
        if (fechaRegistro != null) {
            alumno.setFechaRegistro(fechaRegistro.toLocalDateTime());
        }

        // Campos propios de alumno
        alumno.setMatricula(rs.getString("matricula"));
        alumno.setCarrera(rs.getString("carrera"));
        alumno.setCuatrimestre(rs.getInt("cuatrimestre"));
        alumno.setEdad(rs.getInt("edad"));
        alumno.setGenero(rs.getString("genero"));
        alumno.setContactoEmergencia(rs.getString("contacto_emergencia"));
        alumno.setTipoSangre(rs.getString("tipo_sangre"));
        return alumno;
    }
}
