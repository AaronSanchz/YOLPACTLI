package com.yolpactli.util;

import com.yolpactli.excepciones.CorreoInvalidoException;
import com.yolpactli.excepciones.DatoInvalidoException;

import java.util.regex.Pattern;

/**
 * Validaciones reutilizables. Estas se usan desde la capa de SERVICIO,
 * nunca desde el modelo ni desde el DAO.
 */
public final class Validador {

    private static final Pattern PATRON_CORREO =
            Pattern.compile("^[\\w.+-]+@[\\w-]+\\.[a-zA-Z]{2,}$");

    private Validador() {
        // Clase de solo metodos estaticos, no se instancia
    }

    public static void validarCorreo(String correo) {
        if (correo == null || !PATRON_CORREO.matcher(correo).matches()) {
            throw new CorreoInvalidoException("El correo '" + correo + "' no tiene un formato valido");
        }
    }

    public static void validarNoVacio(String valor, String nombreCampo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' no puede estar vacio");
        }
    }

    public static void validarPassword(String password) {
        if (password == null || password.length() < Constantes.PASSWORD_LONGITUD_MINIMA) {
            throw new DatoInvalidoException(
                    "La contrasena debe tener al menos " + Constantes.PASSWORD_LONGITUD_MINIMA + " caracteres");
        }
    }

    public static void validarRango(int valor, int min, int max, String nombreCampo) {
        if (valor < min || valor > max) {
            throw new DatoInvalidoException(
                    nombreCampo + " debe estar entre " + min + " y " + max + " (recibido: " + valor + ")");
        }
    }

    public static void validarEscalaEmocional(int valor, String nombreCampo) {
        validarRango(valor, Constantes.ESCALA_EMOCIONAL_MIN, Constantes.ESCALA_EMOCIONAL_MAX, nombreCampo);
    }

    public static void validarPositivo(double valor, String nombreCampo) {
        if (valor < 0) {
            throw new DatoInvalidoException(nombreCampo + " no puede ser negativo");
        }
    }
}
