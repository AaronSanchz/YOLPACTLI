package com.yolpactli.excepciones;

/**
 * Se lanza cuando se intenta insertar un registro que viola una
 * restriccion UNIQUE (correo, matricula, numero de empleado,
 * habito del mismo dia, etc.).
 */
public class RegistroDuplicadoException extends RuntimeException {
    public RegistroDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
