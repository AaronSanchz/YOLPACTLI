package com.yolpactli.excepciones;

/**
 * Excepcion generica para datos que no pasan las validaciones
 * de negocio (rangos fuera de limite, campos vacios, etc.)
 * y que no ameritan una excepcion mas especifica.
 */
public class DatoInvalidoException extends RuntimeException {
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
