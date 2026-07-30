package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.TipoAdjunto;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class DiarioAdjunto {

    private int idAdjunto;
    private int idEntrada;
    private TipoAdjunto tipo;
    private String urlArchivo;
    private LocalDateTime fechaSubida;

    public DiarioAdjunto() {
    }

    public DiarioAdjunto(int idEntrada, TipoAdjunto tipo, String urlArchivo) {
        setIdEntrada(idEntrada);
        setTipo(tipo);
        setUrlArchivo(urlArchivo);
        setFechaSubida(LocalDateTime.now());
    }

    public int getIdAdjunto() {
        return idAdjunto;
    }

    public int getIdEntrada() {
        return idEntrada;
    }

    public TipoAdjunto getTipo() {
        return tipo;
    }

    public String getUrlArchivo() {
        return urlArchivo;
    }

    public LocalDateTime getFechaSubida() {
        return fechaSubida;
    }

    public void setIdAdjunto(int idAdjunto) {
        if (idAdjunto < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idAdjunto = idAdjunto;
    }

    public void setIdEntrada(int idEntrada) {
        if (idEntrada <= 0) throw new IllegalArgumentException("El id de la entrada debe ser positivo");
        this.idEntrada = idEntrada;
    }

    public void setTipo(TipoAdjunto tipo) {
        if (tipo == null) throw new IllegalArgumentException("El tipo de adjunto es obligatorio");
        this.tipo = tipo;
    }

    public void setUrlArchivo(String urlArchivo) {
        Validador.validarNoVacio(urlArchivo, "url del archivo");
        this.urlArchivo = urlArchivo.trim();
    }

    public void setFechaSubida(LocalDateTime fechaSubida) {
        this.fechaSubida = fechaSubida;
    }

    @Override
    public String toString() {
        return "Adjunto #" + getIdAdjunto()
                + " | Tipo: " + getTipo()
                + " | Archivo: " + getUrlArchivo()
                + " | Subido: " + com.yolpactli.util.Fechas.formatear(getFechaSubida());
    }
}
