package com.yolpactli.modelo;

import com.yolpactli.util.Validador;
import java.time.LocalDate;

public class RegistroHabitos {

    private int idHabito;
    private int idAlumno;
    private double horasSueno;
    private double aguaLitros;
    private int actividadFisicaMin;
    private int estudioMin;
    private double pantallasHoras;
    private int comidas;
    private boolean cafeina;
    private LocalDate fecha;

    public RegistroHabitos() {
    }

    public RegistroHabitos(int idAlumno, double horasSueno, double aguaLitros,
                            int comidas, LocalDate fecha) {
        setIdAlumno(idAlumno);
        setHorasSueno(horasSueno);
        setAguaLitros(aguaLitros);
        setComidas(comidas);
        setFecha(fecha);
        setActividadFisicaMin(0);
        setEstudioMin(0);
        setPantallasHoras(0);
        setCafeina(false);
    }

    public int getIdHabito() {
        return idHabito;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public double getHorasSueno() {
        return horasSueno;
    }

    public double getAguaLitros() {
        return aguaLitros;
    }

    public int getActividadFisicaMin() {
        return actividadFisicaMin;
    }

    public int getEstudioMin() {
        return estudioMin;
    }

    public double getPantallasHoras() {
        return pantallasHoras;
    }

    public int getComidas() {
        return comidas;
    }

    public boolean isCafeina() {
        return cafeina;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setIdHabito(int idHabito) {
        if (idHabito < 0) throw new IllegalArgumentException("El id no puede ser negativo");
        this.idHabito = idHabito;
    }

    public void setIdAlumno(int idAlumno) {
        if (idAlumno <= 0) throw new IllegalArgumentException("El id del alumno debe ser positivo");
        this.idAlumno = idAlumno;
    }

    public void setHorasSueno(double horasSueno) {
        Validador.validarPositivo(horasSueno, "horas de sueno");
        if (horasSueno > 24) throw new IllegalArgumentException("Las horas de sueno no pueden ser mas de 24");
        this.horasSueno = horasSueno;
    }

    public void setAguaLitros(double aguaLitros) {
        Validador.validarPositivo(aguaLitros, "agua en litros");
        this.aguaLitros = aguaLitros;
    }

    public void setActividadFisicaMin(int actividadFisicaMin) {
        if (actividadFisicaMin < 0) throw new IllegalArgumentException("Los minutos de actividad no pueden ser negativos");
        this.actividadFisicaMin = actividadFisicaMin;
    }

    public void setEstudioMin(int estudioMin) {
        if (estudioMin < 0) throw new IllegalArgumentException("Los minutos de estudio no pueden ser negativos");
        this.estudioMin = estudioMin;
    }

    public void setPantallasHoras(double pantallasHoras) {
        Validador.validarPositivo(pantallasHoras, "horas de pantalla");
        this.pantallasHoras = pantallasHoras;
    }

    public void setComidas(int comidas) {
        Validador.validarRango(comidas, 0, 10, "numero de comidas");
        this.comidas = comidas;
    }

    public void setCafeina(boolean cafeina) {
        this.cafeina = cafeina;
    }

    public void setFecha(LocalDate fecha) {
        if (fecha == null) throw new IllegalArgumentException("La fecha es obligatoria");
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "Habitos #" + getIdHabito()
                + " | Alumno: " + getIdAlumno()
                + " | Sueno: " + getHorasSueno() + "h"
                + " | Agua: " + getAguaLitros() + "L"
                + " | Actividad fisica: " + getActividadFisicaMin() + " min"
                + " | Cafeina: " + (isCafeina() ? "Si" : "No")
                + " | Fecha: " + com.yolpactli.util.Fechas.formatear(getFecha());
    }
}
