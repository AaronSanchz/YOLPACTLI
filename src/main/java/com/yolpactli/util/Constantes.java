package com.yolpactli.util;

/**
 * Valores fijos usados en distintas partes del proyecto.
 * Aqui tambien viven los datos de conexion a MySQL que usa ConexionBD.
 */
public final class Constantes {

    private Constantes() {
        // Clase de solo constantes, no se instancia
    }

    // --- Conexion a base de datos ---
    // TODO: ajustar host/puerto/usuario/password segun su entorno (local o servidor del equipo)
    public static final String DB_URL =
            "jdbc:mysql://localhost:3306/yolpactli?useSSL=false&serverTimezone=America/Mexico_City";
    public static final String DB_USUARIO = "root";
    public static final String DB_PASSWORD = "CAMBIA_ESTA_PASSWORD";

    // --- Reglas de validacion (reflejan los CHECK del SQL) ---
    public static final int ESCALA_EMOCIONAL_MIN = 1;
    public static final int ESCALA_EMOCIONAL_MAX = 10;

    public static final int CALIFICACION_CHATBOT_MIN = 1;
    public static final int CALIFICACION_CHATBOT_MAX = 5;

    public static final int PASSWORD_LONGITUD_MINIMA = 8;

    public static final String IDIOMA_POR_DEFECTO = "es";
}
