package com.yolpactli.modelo;

import com.yolpactli.util.Fechas;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class InteraccionChatbot {

    private int idInteraccion;
    private int idAlumno;
    private String mensaje;
    private String respuesta;
    private LocalDateTime fechaHora;
    private String tipoConsulta;
    private Integer calificacion;

    public InteraccionChatbot() {
    }

    public InteraccionChatbot(int idAlumno, String mensaje) {
        setIdAlumno(idAlumno);
        setMensaje(mensaje);
        setFechaHora(LocalDateTime.now());
    }

    public int getIdInteraccion() {
        return idInteraccion;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getRespuesta() {
        return respuesta == null ? "Sin respuesta todavia" : respuesta;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getTipoConsulta() {
        return tipoConsulta == null ? "General" : tipoConsulta;
    }

    public Integer getCalificacion() {
        return calificacion;
    }

    public void setIdInteraccion(int idInteraccion) {
        if (idInteraccion < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idInteraccion = idInteraccion;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setMensaje(String mensaje) {
        Validador.validarNoVacio(mensaje, "mensaje");
        this.mensaje = mensaje.trim();
    }

    public void setRespuesta(String respuesta) {
        this.respuesta = respuesta;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setTipoConsulta(String tipoConsulta) {
        this.tipoConsulta = tipoConsulta;
    }

    public void setCalificacion(Integer calificacion) {
        if (calificacion != null) {
            Validador.validarRango(calificacion, 1, 5, "calificacion");
        }
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return "Chatbot #" + getIdInteraccion()
                + " | Alumno: " + getIdAlumno()
                + " | Tipo: " + getTipoConsulta()
                + " | Fecha: " + Fechas.formatear(getFechaHora())
                + " | Calificacion: " + (getCalificacion() != null ? getCalificacion() + "/5" : "Sin calificar");
    }
}
