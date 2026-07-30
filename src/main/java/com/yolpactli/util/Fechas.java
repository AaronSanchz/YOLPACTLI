package com.yolpactli.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.format.DateTimeFormatter;

/**
 * Utilidades de fecha reutilizables en el proyecto.
 */
public final class Fechas {

    public static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Fechas() {
        // Clase de solo metodos estaticos, no se instancia
    }

    public static String formatear(LocalDate fecha) {
        return fecha == null ? "" : fecha.format(FORMATO_FECHA);
    }

    public static String formatear(LocalDateTime fechaHora) {
        return fechaHora == null ? "" : fechaHora.format(FORMATO_FECHA_HORA);
    }

    public static int calcularEdad(LocalDate fechaNacimiento) {
        if (fechaNacimiento == null) {
            return 0;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    public static boolean esRangoValido(LocalDate inicio, LocalDate fin) {
        if (inicio == null || fin == null) {
            return true; // fecha limite es opcional en Objetivo, por ejemplo
        }
        return !fin.isBefore(inicio);
    }

    public static boolean esMismoDia(LocalDateTime a, LocalDateTime b) {
        return a != null && b != null && a.toLocalDate().isEqual(b.toLocalDate());
    }
}
