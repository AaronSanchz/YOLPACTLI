package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.Animo;
import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

public class RegistroEmocional {

    private int idRegistro;
    private int idAlumno;
    private Animo animo;
    private int estres;
    private int ansiedad;
    private int motivacion;
    private int energia;
    private LocalDateTime fechaHora;

    public RegistroEmocional() {
    }

    public RegistroEmocional(int idAlumno, Animo animo, int estres,
                              int ansiedad, int motivacion, int energia) {
        setIdAlumno(idAlumno);
        setAnimo(animo);
        setEstres(estres);
        setAnsiedad(ansiedad);
        setMotivacion(motivacion);
        setEnergia(energia);
        setFechaHora(LocalDateTime.now());
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public Animo getAnimo() {
        return animo;
    }

    public int getEstres() {
        return estres;
    }

    public int getAnsiedad() {
        return ansiedad;
    }

    public int getMotivacion() {
        return motivacion;
    }

    public int getEnergia() {
        return energia;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setIdRegistro(int idRegistro) {
        if (idRegistro < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idRegistro = idRegistro;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setAnimo(Animo animo) {
        if (animo == null) throw new IllegalArgumentException("El animo es obligatorio");
        this.animo = animo;
    }

    public void setEstres(int estres) {
        Validador.validarEscalaEmocional(estres, "estres");
        this.estres = estres;
    }

    public void setAnsiedad(int ansiedad) {
        Validador.validarEscalaEmocional(ansiedad, "ansiedad");
        this.ansiedad = ansiedad;
    }

    public void setMotivacion(int motivacion) {
        Validador.validarEscalaEmocional(motivacion, "motivacion");
        this.motivacion = motivacion;
    }

    public void setEnergia(int energia) {
        Validador.validarEscalaEmocional(energia, "energia");
        this.energia = energia;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    @Override
    public String toString() {
        return "Registro emocional #" + getIdRegistro()
                + " | Alumno: " + getIdAlumno()
                + " | Animo: " + getAnimo()
                + " | Estres: " + getEstres() + "/10"
                + " | Ansiedad: " + getAnsiedad() + "/10"
                + " | Motivacion: " + getMotivacion() + "/10"
                + " | Energia: " + getEnergia() + "/10"
                + " | Fecha: " + com.yolpactli.util.Fechas.formatear(getFechaHora());
    }
}
