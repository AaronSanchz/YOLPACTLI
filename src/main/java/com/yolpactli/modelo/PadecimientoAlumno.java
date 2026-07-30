package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.EstadoPadecimiento;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class PadecimientoAlumno {

    private int idRegistro;
    private int idAlumno;
    private int idPadecimiento;
    private LocalDate fechaDiagnostico;
    private LocalDateTime fechaRegistro;
    private EstadoPadecimiento estadoPadecimiento;
    private String observaciones;
    private String institucionExpide;
    private String docCertificadoUrl;
    private LocalDateTime docFechaSubida;

    public PadecimientoAlumno() {
    }

    public PadecimientoAlumno(int idAlumno, int idPadecimiento, LocalDate fechaDiagnostico,
                               EstadoPadecimiento estadoPadecimiento) {
        setIdAlumno(idAlumno);
        setIdPadecimiento(idPadecimiento);
        setFechaDiagnostico(fechaDiagnostico);
        setEstadoPadecimiento(estadoPadecimiento);
        setFechaRegistro(LocalDateTime.now());
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public int getIdPadecimiento() {
        return idPadecimiento;
    }

    public LocalDate getFechaDiagnostico() {
        return fechaDiagnostico;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public EstadoPadecimiento getEstadoPadecimiento() {
        return estadoPadecimiento;
    }

    public String getObservaciones() {
        return observaciones == null ? "Sin observaciones" : observaciones;
    }

    public String getInstitucionExpide() {
        return institucionExpide;
    }

    public String getDocCertificadoUrl() {
        return docCertificadoUrl;
    }

    public LocalDateTime getDocFechaSubida() {
        return docFechaSubida;
    }

    public void setIdRegistro(int idRegistro) {
        if (idRegistro < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idRegistro = idRegistro;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setIdPadecimiento(int idPadecimiento) {
        if (idPadecimiento <= 0) throw new IllegalArgumentException("El id del padecimiento debe ser positivo");
        this.idPadecimiento = idPadecimiento;
    }

    public void setFechaDiagnostico(LocalDate fechaDiagnostico) {
        if (fechaDiagnostico == null) throw new IllegalArgumentException("La fecha de diagnostico es obligatoria");
        if (fechaDiagnostico.isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("La fecha de diagnostico no puede ser futura");
        }
        this.fechaDiagnostico = fechaDiagnostico;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    public void setEstadoPadecimiento(EstadoPadecimiento estadoPadecimiento) {
        if (estadoPadecimiento == null) throw new IllegalArgumentException("El estado del padecimiento es obligatorio");
        this.estadoPadecimiento = estadoPadecimiento;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public void setInstitucionExpide(String institucionExpide) {
        this.institucionExpide = institucionExpide;
    }

    public void setDocCertificadoUrl(String docCertificadoUrl) {
        this.docCertificadoUrl = docCertificadoUrl;
    }

    public void setDocFechaSubida(LocalDateTime docFechaSubida) {
        this.docFechaSubida = docFechaSubida;
    }

    @Override
    public String toString() {
        return "Padecimiento del alumno " + getIdAlumno()
                + " | Estado: " + getEstadoPadecimiento()
                + " | Diagnostico: " + com.yolpactli.util.Fechas.formatear(getFechaDiagnostico())
                + " | Observaciones: " + getObservaciones();
    }
}
