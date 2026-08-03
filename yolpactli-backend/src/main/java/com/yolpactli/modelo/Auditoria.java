package com.yolpactli.modelo;

import com.yolpactli.util.Fechas;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class Auditoria {

    private int idAuditoria;
    private int idUsuario;
    private String accion;
    private String tablaAfectada;
    private String descripcion;
    private LocalDateTime fechaHora;
    private String ip;

    public Auditoria() {
    }

    public Auditoria(int idUsuario, String accion, String tablaAfectada, String ip) {
        setIdUsuario(idUsuario);
        setAccion(accion);
        setTablaAfectada(tablaAfectada);
        setIp(ip);
        setFechaHora(LocalDateTime.now());
    }

    public int getIdAuditoria() {
        return idAuditoria;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public String getAccion() {
        return accion;
    }

    public String getTablaAfectada() {
        return tablaAfectada;
    }

    public String getDescripcion() {
        return descripcion == null ? "" : descripcion;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public String getIp() {
        return ip == null ? "N/D" : ip;
    }

    public void setIdAuditoria(int idAuditoria) {
        if (idAuditoria < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idAuditoria = idAuditoria;
    }

    public void setIdUsuario(int idUsuario) {
        if (idUsuario <= 0) throw new IllegalArgumentException("El id del usuario debe ser positivo");
        this.idUsuario = idUsuario;
    }

    public void setAccion(String accion) {
        Validador.validarNoVacio(accion, "accion");
        this.accion = accion.trim();
    }

    public void setTablaAfectada(String tablaAfectada) {
        Validador.validarNoVacio(tablaAfectada, "tabla afectada");
        this.tablaAfectada = tablaAfectada.trim();
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    @Override
    public String toString() {
        return Fechas.formatear(getFechaHora())
                + " | Usuario " + getIdUsuario()
                + " | " + getAccion() + " en " + getTablaAfectada()
                + " | IP: " + getIp();
    }
}
