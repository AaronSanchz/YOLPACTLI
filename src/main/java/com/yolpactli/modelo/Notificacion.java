package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.TipoNotificacion;
import com.yolpactli.util.Fechas;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class Notificacion {

    private int idNotificacion;
    private int idAlumno;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaHora;
    private TipoNotificacion tipoNotificacion;
    private boolean leida;

    public Notificacion() {
    }

    public Notificacion(int idAlumno, String titulo, String mensaje, TipoNotificacion tipoNotificacion) {
        setIdAlumno(idAlumno);
        setTitulo(titulo);
        setMensaje(mensaje);
        setTipoNotificacion(tipoNotificacion);
        setFechaHora(LocalDateTime.now());
        setLeida(false);
    }

    public int getIdNotificacion() {
        return idNotificacion;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public TipoNotificacion getTipoNotificacion() {
        return tipoNotificacion;
    }

    public boolean isLeida() {
        return leida;
    }

    public void setIdNotificacion(int idNotificacion) {
        if (idNotificacion < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idNotificacion = idNotificacion;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setTitulo(String titulo) {
        Validador.validarNoVacio(titulo, "titulo");
        this.titulo = titulo.trim();
    }

    public void setMensaje(String mensaje) {
        Validador.validarNoVacio(mensaje, "mensaje");
        this.mensaje = mensaje.trim();
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setTipoNotificacion(TipoNotificacion tipoNotificacion) {
        if (tipoNotificacion == null) throw new IllegalArgumentException("El tipo de notificacion es obligatorio");
        this.tipoNotificacion = tipoNotificacion;
    }

    public void setLeida(boolean leida) {
        this.leida = leida;
    }

    @Override
    public String toString() {
        return "[" + (isLeida() ? "Leida" : "Nueva") + "] " + getTitulo()
                + " | " + getMensaje()
                + " | Tipo: " + getTipoNotificacion()
                + " | " + Fechas.formatear(getFechaHora());
    }
}
