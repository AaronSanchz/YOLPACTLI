package com.yolpactli.conexion;

import com.yolpactli.excepciones.PersistenciaException;
import com.yolpactli.util.Constantes;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Unica responsabilidad: crear conexiones hacia MySQL.
 * Todas las clases DAO usan ConexionBD.obtenerConexion().
 *
 * Requiere el conector "mysql-connector-j" en el classpath (dependencia
 * de Maven: mysql:mysql-connector-j).
 */
public final class ConexionBD {

    private ConexionBD() {
        // Clase de solo metodos estaticos, no se instancia
    }

    public static Connection obtenerConexion() {
        try {
            return DriverManager.getConnection(
                    Constantes.DB_URL,
                    Constantes.DB_USUARIO,
                    Constantes.DB_PASSWORD
            );
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible conectar a la base de datos yolpactli", e);
        }
    }
}
