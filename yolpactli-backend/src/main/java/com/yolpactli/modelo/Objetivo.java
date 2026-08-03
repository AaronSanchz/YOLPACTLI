package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.CategoriaObjetivo;
import com.yolpactli.modelo.enums.EstadoObjetivo;
import com.yolpactli.util.Fechas;
import com.yolpactli.util.Validador;
import java.time.LocalDate;

public class Objetivo {

    private int idObjetivo;
    private int idAlumno;
    private String titulo;
    private String descripcion;
    private LocalDate fechaInicio;
    private LocalDate fechaLimite;
    private EstadoObjetivo estado;
    private CategoriaObjetivo categoria;

    public Objetivo() {
    }

    public Objetivo(int idAlumno, String titulo, LocalDate fechaInicio, CategoriaObjetivo categoria) {
        setIdAlumno(idAlumno);
        setTitulo(titulo);
        setFechaInicio(fechaInicio);
        setCategoria(categoria);
        setEstado(EstadoObjetivo.EN_PROGRESO);
    }

    public int getIdObjetivo() {
        return idObjetivo;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescripcion() {
        return descripcion == null ? "Sin descripcion" : descripcion;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    public EstadoObjetivo getEstado() {
        return estado;
    }

    public CategoriaObjetivo getCategoria() {
        return categoria;
    }

    public void setIdObjetivo(int idObjetivo) {
        if (idObjetivo < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idObjetivo = idObjetivo;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setTitulo(String titulo) {
        Validador.validarNoVacio(titulo, "titulo");
        this.titulo = titulo.trim();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFechaInicio(LocalDate fechaInicio) {
        if (fechaInicio == null) throw new IllegalArgumentException("La fecha de inicio es obligatoria");
        this.fechaInicio = fechaInicio;
    }

    public void setFechaLimite(LocalDate fechaLimite) {
        if (!Fechas.esRangoValido(this.fechaInicio, fechaLimite)) {
            throw new IllegalArgumentException("La fecha limite no puede ser anterior a la fecha de inicio");
        }
        this.fechaLimite = fechaLimite;
    }

    public void setEstado(EstadoObjetivo estado) {
        if (estado == null) throw new IllegalArgumentException("El estado es obligatorio");
        this.estado = estado;
    }

    public void setCategoria(CategoriaObjetivo categoria) {
        if (categoria == null) throw new IllegalArgumentException("La categoria es obligatoria");
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Objetivo #" + getIdObjetivo()
                + " | " + getTitulo()
                + " | Categoria: " + getCategoria()
                + " | Estado: " + getEstado()
                + " | Inicio: " + Fechas.formatear(getFechaInicio())
                + " | Limite: " + (getFechaLimite() != null ? Fechas.formatear(getFechaLimite()) : "Sin definir");
    }
}
