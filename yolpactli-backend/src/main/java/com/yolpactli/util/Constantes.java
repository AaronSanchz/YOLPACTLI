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
        "jdbc:mysql://localhost:3306/yolpactli?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    public static final String DB_USUARIO = "root";
    public static final String DB_PASSWORD = "Mipollo13$";

    // --- Reglas de validacion (reflejan los CHECK del SQL) ---
    public static final int ESCALA_EMOCIONAL_MIN = 1;
    public static final int ESCALA_EMOCIONAL_MAX = 10;

    public static final int CALIFICACION_CHATBOT_MIN = 1;
    public static final int CALIFICACION_CHATBOT_MAX = 5;

    public static final int PASSWORD_LONGITUD_MINIMA = 8;

    public static final String IDIOMA_POR_DEFECTO = "es";
}
