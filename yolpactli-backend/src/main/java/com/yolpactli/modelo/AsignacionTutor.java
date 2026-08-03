package com.yolpactli.modelo;

import com.yolpactli.util.Validador;
import java.time.LocalDate;

public class AsignacionTutor {

    private int idAsignacion;
    private int idAlumno;
    private int idMaestro;
    private LocalDate fechaAsignacion;
    private String cicloEscolar;
    private boolean activo;

    public AsignacionTutor() {
    }

    public AsignacionTutor(int idAlumno, int idMaestro, LocalDate fechaAsignacion, String cicloEscolar) {
        setIdAlumno(idAlumno);
        setIdMaestro(idMaestro);
        setFechaAsignacion(fechaAsignacion);
        setCicloEscolar(cicloEscolar);
        setActivo(true);
    }

    public int getIdAsignacion() {
        return idAsignacion;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public int getIdMaestro() {
        return idMaestro;
    }

    public LocalDate getFechaAsignacion() {
        return fechaAsignacion;
    }

    public String getCicloEscolar() {
        return cicloEscolar == null ? "" : cicloEscolar.trim().toUpperCase();
    }

    public boolean isActivo() {
        return activo;
    }

    public void setIdAsignacion(int idAsignacion) {
        if (idAsignacion < 0) throw new IllegalArgumentException("El id de asignacion no puede ser negativo");
        this.idAsignacion = idAsignacion;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setIdMaestro(int idMaestro) {
        if (idMaestro <= 0) throw new IllegalArgumentException("El id del maestro debe ser positivo");
        this.idMaestro = idMaestro;
    }

    public void setFechaAsignacion(LocalDate fechaAsignacion) {
        if (fechaAsignacion == null) throw new IllegalArgumentException("La fecha de asignacion es obligatoria");
        this.fechaAsignacion = fechaAsignacion;
    }

    public void setCicloEscolar(String cicloEscolar) {
        Validador.validarNoVacio(cicloEscolar, "ciclo escolar");
        this.cicloEscolar = cicloEscolar.trim();
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    @Override
    public String toString() {
        return "Asignacion #" + getIdAsignacion()
                + " | Alumno: " + getIdAlumno()
                + " | Maestro: " + getIdMaestro()
                + " | Fecha: " + com.yolpactli.util.Fechas.formatear(getFechaAsignacion())
                + " | Ciclo: " + getCicloEscolar()
                + " | Activo: " + (isActivo() ? "Si" : "No");
    }
}
