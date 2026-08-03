package com.yolpactli.modelo;

import com.yolpactli.util.Validador;

public class CatalogoPadecimiento {

    private int idPadecimiento;
    private String codigo;
    private String nombre;
    private String categoria;
    private String descripcion;
    private boolean activo;

    public CatalogoPadecimiento() {
    }

    public CatalogoPadecimiento(String codigo, String nombre, String categoria) {
        setCodigo(codigo);
        setNombre(nombre);
        setCategoria(categoria);
        setActivo(true);
    }

    public int getIdPadecimiento() {
        return idPadecimiento;
    }

    public String getCodigo() {
        return codigo == null ? "" : codigo.trim().toUpperCase();
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescripcion() {
        return descripcion == null ? "Sin descripcion" : descripcion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setIdPadecimiento(int idPadecimiento) {
        if (idPadecimiento < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idPadecimiento = idPadecimiento;
    }

    public void setCodigo(String codigo) {
        Validador.validarNoVacio(codigo, "codigo");
        this.codigo = codigo.trim();
    }

    public void setNombre(String nombre) {
        Validador.validarNoVacio(nombre, "nombre");
        this.nombre = nombre.trim();
    }

    public void setCategoria(String categoria) {
        Validador.validarNoVacio(categoria, "categoria");
        this.categoria = categoria.trim();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "[" + getCodigo() + "] " + getNombre()
                + " | Categoria: " + getCategoria()
                + " | Activo: " + (isActivo() ? "Si" : "No");
    }
}
