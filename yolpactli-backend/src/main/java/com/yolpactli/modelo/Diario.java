package com.yolpactli.modelo;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Privado: el MaestroTutor nunca tiene acceso a esta clase (regla de negocio).
 */
public class Diario {

    private int idEntrada;
    private int idAlumno;
    private String texto;
    private String notasRapidas;
    private LocalDateTime fechaHora;
    private List<DiarioAdjunto> adjuntos;

    public Diario() {
        this.adjuntos = new ArrayList<>();
    }

    public Diario(int idAlumno, String texto, String notasRapidas) {
        this.adjuntos = new ArrayList<>();
        setIdAlumno(idAlumno);
        setTexto(texto);
        setNotasRapidas(notasRapidas);
        setFechaHora(LocalDateTime.now());
    }

    public void agregarAdjunto(DiarioAdjunto adjunto) {
        if (adjunto == null) throw new IllegalArgumentException("El adjunto no puede ser nulo");
        this.adjuntos.add(adjunto);
    }

    public int getIdEntrada() {
        return idEntrada;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getTexto() {
        return texto;
    }

    public String getNotasRapidas() {
        return notasRapidas;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public List<DiarioAdjunto> getAdjuntos() {
        return adjuntos;
    }

    public void setIdEntrada(int idEntrada) {
        if (idEntrada < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idEntrada = idEntrada;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public void setNotasRapidas(String notasRapidas) {
        if (notasRapidas != null && notasRapidas.length() > 500) {
            throw new IllegalArgumentException("Las notas rapidas no pueden superar 500 caracteres");
        }
        this.notasRapidas = notasRapidas;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setAdjuntos(List<DiarioAdjunto> adjuntos) {
        this.adjuntos = adjuntos == null ? new ArrayList<>() : adjuntos;
    }

    @Override
    public String toString() {
        return "Entrada de diario #" + getIdEntrada()
                + " | Alumno: " + getIdAlumno()
                + " | Fecha: " + com.yolpactli.util.Fechas.formatear(getFechaHora())
                + " | Adjuntos: " + getAdjuntos().size();
    }
}
