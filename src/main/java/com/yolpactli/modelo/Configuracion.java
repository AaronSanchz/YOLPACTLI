package com.yolpactli.modelo;

import java.time.LocalTime;

public class Configuracion {

    private int idConfig;
    private int idAlumno;
    private String idioma;
    private boolean notificacionesPush;
    private LocalTime horarioSilencioInicio;
    private LocalTime horarioSilencioFin;
    private boolean consentimientoTutorMaestro;
    private boolean consentimientoPadecimientosTutor;
    private boolean terminosAceptados;

    public Configuracion() {
    }

    public Configuracion(int idAlumno) {
        setIdAlumno(idAlumno);
        setIdioma("es");
        setNotificacionesPush(true);
        setConsentimientoTutorMaestro(false);
        setConsentimientoPadecimientosTutor(false);
        setTerminosAceptados(false);
    }

    public int getIdConfig() {
        return idConfig;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getIdioma() {
        return idioma == null ? "" : idioma.trim().toLowerCase();
    }

    public boolean isNotificacionesPush() {
        return notificacionesPush;
    }

    public LocalTime getHorarioSilencioInicio() {
        return horarioSilencioInicio;
    }

    public LocalTime getHorarioSilencioFin() {
        return horarioSilencioFin;
    }

    public boolean isConsentimientoTutorMaestro() {
        return consentimientoTutorMaestro;
    }

    public boolean isConsentimientoPadecimientosTutor() {
        return consentimientoPadecimientosTutor;
    }

    public boolean isTerminosAceptados() {
        return terminosAceptados;
    }

    public void setIdConfig(int idConfig) {
        if (idConfig < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idConfig = idConfig;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setIdioma(String idioma) {
        if (idioma == null || !idioma.matches("[a-zA-Z]{2}")) {
            throw new IllegalArgumentException("El idioma debe ser un codigo de 2 letras (ej. 'es', 'en')");
        }
        this.idioma = idioma;
    }

    public void setNotificacionesPush(boolean notificacionesPush) {
        this.notificacionesPush = notificacionesPush;
    }

    public void setHorarioSilencioInicio(LocalTime horarioSilencioInicio) {
        this.horarioSilencioInicio = horarioSilencioInicio;
    }

    public void setHorarioSilencioFin(LocalTime horarioSilencioFin) {
        this.horarioSilencioFin = horarioSilencioFin;
    }

    public void setConsentimientoTutorMaestro(boolean consentimientoTutorMaestro) {
        this.consentimientoTutorMaestro = consentimientoTutorMaestro;
    }

    public void setConsentimientoPadecimientosTutor(boolean consentimientoPadecimientosTutor) {
        this.consentimientoPadecimientosTutor = consentimientoPadecimientosTutor;
    }

    public void setTerminosAceptados(boolean terminosAceptados) {
        this.terminosAceptados = terminosAceptados;
    }

    @Override
    public String toString() {
        return "Configuracion del alumno " + getIdAlumno()
                + " | Idioma: " + getIdioma()
                + " | Notificaciones push: " + (isNotificacionesPush() ? "Si" : "No")
                + " | Terminos aceptados: " + (isTerminosAceptados() ? "Si" : "No");
    }
}
