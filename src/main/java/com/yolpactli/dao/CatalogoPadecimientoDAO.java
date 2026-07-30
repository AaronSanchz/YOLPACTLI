package com.yolpactli.dao;

import com.yolpactli.conexion.ConexionBD;
import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.excepciones.UsuarioNoEncontradoException;
import com.yolpactli.interfaces.CRUD;
import com.yolpactli.modelo.CatalogoPadecimiento;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CatalogoPadecimientoDAO implements CRUD<CatalogoPadecimiento> {

    @Override
    public void insertar(CatalogoPadecimiento p) {
        String sql = "INSERT INTO catalogo_padecimiento (codigo, nombre, categoria, descripcion, activo) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, p.getCodigo());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getCategoria());
            ps.setString(4, p.getDescripcion());
            ps.setBoolean(5, p.isActivo());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) p.setIdPadecimiento(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar padecimiento en catalogo", e);
        }
    }

    @Override
    public void actualizar(CatalogoPadecimiento p) {
        String sql = "UPDATE catalogo_padecimiento SET nombre = ?, categoria = ?, descripcion = ?, "
                + "activo = ? WHERE id_padecimiento = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getCategoria());
            ps.setString(3, p.getDescripcion());
            ps.setBoolean(4, p.isActivo());
            ps.setInt(5, p.getIdPadecimiento());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar padecimiento", e);
        }
    }

    @Override
    public void eliminar(int id) {
        // Se recomienda "desactivar" en vez de borrar, porque padecimiento_alumno
        // usa ON DELETE RESTRICT hacia esta tabla.
        String sql = "UPDATE catalogo_padecimiento SET activo = FALSE WHERE id_padecimiento = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al desactivar padecimiento", e);
        }
    }

    @Override
    public CatalogoPadecimiento consultarPorId(int id) {
        String sql = "SELECT * FROM catalogo_padecimiento WHERE id_padecimiento = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapear(rs);
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar padecimiento", e);
        }
        throw new UsuarioNoEncontradoException("No existe padecimiento con id " + id);
    }

    public List<CatalogoPadecimiento> listarActivos() {
        List<CatalogoPadecimiento> resultado = new ArrayList<>();
        String sql = "SELECT * FROM catalogo_padecimiento WHERE activo = TRUE ORDER BY nombre";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al listar catalogo de padecimientos", e);
        }
        return resultado;
    }

    private CatalogoPadecimiento mapear(ResultSet rs) throws SQLException {
        CatalogoPadecimiento p = new CatalogoPadecimiento();
        p.setIdPadecimiento(rs.getInt("id_padecimiento"));
        p.setCodigo(rs.getString("codigo"));
        p.setNombre(rs.getString("nombre"));
        p.setCategoria(rs.getString("categoria"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setActivo(rs.getBoolean("activo"));
        return p;
    }
}
