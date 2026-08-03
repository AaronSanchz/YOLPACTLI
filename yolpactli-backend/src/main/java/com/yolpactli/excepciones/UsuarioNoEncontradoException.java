package com.yolpactli.excepciones;

/**
 * Se lanza cuando se busca un usuario (o alumno, maestro, etc.)
 * por id o correo y no existe en la base de datos.
 */
public class UsuarioNoEncontradoException extends RuntimeException {
    public UsuarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
