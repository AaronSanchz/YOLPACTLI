package com.yolpactli.excepciones;

/**
 * Se lanza cuando un correo no cumple el formato esperado
 * o ya esta registrado con otro rol distinto al esperado.
 */
public class CorreoInvalidoException extends RuntimeException {
    public CorreoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
