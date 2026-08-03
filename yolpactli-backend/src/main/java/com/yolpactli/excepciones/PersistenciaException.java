package com.yolpactli.excepciones;

/**
 * Envuelve errores de SQL/JDBC (SQLException) para que las capas
 * de servicio y controlador no dependan directamente de java.sql.
 */
public class PersistenciaException extends RuntimeException {
    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
