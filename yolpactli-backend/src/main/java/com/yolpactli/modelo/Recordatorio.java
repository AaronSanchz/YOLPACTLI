package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.FrecuenciaRecordatorio;
import com.yolpactli.util.Fechas;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class Recordatorio {

    private int idRecordatorio;
    private int idAlumno;
    private String titulo;
    private LocalDateTime fechaHora;
    private FrecuenciaRecordatorio frecuencia;
    private boolean activo;

    public Recordatorio() {
    }

    public Recordatorio(int idAlumno, String titulo, LocalDateTime fechaHora,
                         FrecuenciaRecordatorio frecuencia) {
        setIdAlumno(idAlumno);
        setTitulo(titulo);
        setFechaHora(fechaHora);
        setFrecuencia(frecuencia);
        setActivo(true);
    }

    public int getIdRecordatorio() {
        return idRecordatorio;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getTitulo() {
        return titulo;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public FrecuenciaRecordatorio getFrecuencia() {
        return frecuencia;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setIdRecordatorio(int idRecordatorio) {
        if (idRecordatorio < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idRecordatorio = idRecordatorio;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setTitulo(String titulo) {
        Validador.validarNoVacio(titulo, "titulo");
        this.titulo = titulo.trim();
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        if (fechaHora == null) throw new IllegalArgumentException("La fecha y hora son obligatorias");
        this.fechaHora = fechaHora;
    }

    public void setFrecuencia(FrecuenciaRecordatorio frecuencia) {
        if (frecuencia == null) throw new IllegalArgumentException("La frecuencia es obligatoria");
        this.frecuencia = frecuencia;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Recordatorio #" + getIdRecordatorio()
                + " | " + getTitulo()
                + " | " + Fechas.formatear(getFechaHora())
                + " | Frecuencia: " + getFrecuencia()
                + " | Activo: " + (isActivo() ? "Si" : "No");
    }
}
