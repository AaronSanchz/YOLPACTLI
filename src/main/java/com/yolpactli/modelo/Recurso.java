package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.TipoRecurso;
import com.yolpactli.modelo.enums.Visibilidad;
import com.yolpactli.util.Fechas;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class Recurso {

    private int idRecurso;
    private int idAdministrador;
    private String titulo;
    private TipoRecurso tipoRecurso;
    private String url;
    private String descripcion;
    private String categoria;
    private LocalDateTime fechaPublicacion;
    private Visibilidad visibilidad;

    public Recurso() {
    }

    public Recurso(int idAdministrador, String titulo, TipoRecurso tipoRecurso, String url) {
        setIdAdministrador(idAdministrador);
        setTitulo(titulo);
        setTipoRecurso(tipoRecurso);
        setUrl(url);
        setFechaPublicacion(LocalDateTime.now());
        setVisibilidad(Visibilidad.PUBLICA);
    }

    public int getIdRecurso() {
        return idRecurso;
    }

    public int getIdAdministrador() {
        return idAdministrador;
    }

    public String getTitulo() {
        return titulo;
    }

    public TipoRecurso getTipoRecurso() {
        return tipoRecurso;
    }

    public String getUrl() {
        return url;
    }

    public String getDescripcion() {
        return descripcion == null ? "Sin descripcion" : descripcion;
    }

    public String getCategoria() {
        return categoria;
    }

    public LocalDateTime getFechaPublicacion() {
        return fechaPublicacion;
    }

    public Visibilidad getVisibilidad() {
        return visibilidad;
    }

    public void setIdRecurso(int idRecurso) {
        if (idRecurso < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idRecurso = idRecurso;
    }

    public void setIdAdministrador(int idAdministrador) {
        if (idAdministrador <= 0) throw new IllegalArgumentException("El id del administrador debe ser positivo");
        this.idAdministrador = idAdministrador;
    }

    public void setTitulo(String titulo) {
        Validador.validarNoVacio(titulo, "titulo");
        this.titulo = titulo.trim();
    }

    public void setTipoRecurso(TipoRecurso tipoRecurso) {
        if (tipoRecurso == null) throw new IllegalArgumentException("El tipo de recurso es obligatorio");
        this.tipoRecurso = tipoRecurso;
    }

    public void setUrl(String url) {
        Validador.validarNoVacio(url, "url");
        this.url = url.trim();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setFechaPublicacion(LocalDateTime fechaPublicacion) {
        this.fechaPublicacion = fechaPublicacion;
    }

    public void setVisibilidad(Visibilidad visibilidad) {
        if (visibilidad == null) throw new IllegalArgumentException("La visibilidad es obligatoria");
        this.visibilidad = visibilidad;
    }

    @Override
    public String toString() {
        return "[" + getTipoRecurso() + "] " + getTitulo()
                + " | " + getUrl()
                + " | Publicado: " + Fechas.formatear(getFechaPublicacion())
                + " | Visibilidad: " + getVisibilidad();
    }
}
