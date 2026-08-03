package com.yolpactli.modelo;

import com.yolpactli.util.Validador;
import java.time.LocalDateTime;

/**
 * Clase abstracta base para cualquier persona del sistema (ABSTRACCION).
 * No se guarda en tabla propia: sus atributos viven en "usuario" junto
 * con los de la clase Usuario.
 */
public abstract class Persona {

    private int id;
    private String nombre;
    private String apellidos;
    private String correo;
    private LocalDateTime fechaRegistro;

    public Persona() {
    }

    // El constructor NO asigna los atributos directamente: llama a los setters,
    // para que las validaciones se apliquen tambien al construir el objeto.
    public Persona(String nombre, String apellidos, String correo) {
        setNombre(nombre);
        setApellidos(apellidos);
        setCorreo(correo);
    }

    /** Metodo abstracto: cada subclase concreta describe su propio rol (POLIMORFISMO). */
    public abstract String getDescripcionRol();

    // ---------- Getters ----------
    // Regla del proyecto: los getters de tipo int regresan el valor "crudo".
    // Los getters de otros tipos regresan una salida ya formateada para mostrarse.

    public int getId() {
        return id;
    }

    public String getNombre() {
        // Formato de salida: primera letra de cada palabra en mayuscula
        return capitalizar(nombre);
    }

    public String getApellidos() {
        return capitalizar(apellidos);
    }

    public String getCorreo() {
        return correo == null ? "" : correo.trim().toLowerCase();
    }

    // Este getter regresa el tipo LocalDateTime "crudo" (no String) a proposito:
    // el DAO lo necesita asi para armar las consultas SQL. El formato bonito
    // para pantalla se aplica en toString(), llamando a Fechas.formatear(...).
    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    // ---------- Setters con validaciones ----------

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El id no puede ser negativo");
        }
        this.id = id;
    }

    public void setNombre(String nombre) {
        Validador.validarNoVacio(nombre, "nombre");
        this.nombre = nombre.trim();
    }

    public void setApellidos(String apellidos) {
        Validador.validarNoVacio(apellidos, "apellidos");
        this.apellidos = apellidos.trim();
    }

    public void setCorreo(String correo) {
        Validador.validarCorreo(correo);
        this.correo = correo.trim();
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    private String capitalizar(String texto) {
        if (texto == null || texto.isEmpty()) {
            return "";
        }
        String[] palabras = texto.trim().toLowerCase().split("\\s+");
        StringBuilder resultado = new StringBuilder();
        for (String palabra : palabras) {
            resultado.append(Character.toUpperCase(palabra.charAt(0)))
                     .append(palabra.substring(1))
                     .append(" ");
        }
        return resultado.toString().trim();
    }

    // toString llama a los getters, nunca a los atributos directamente
    @Override
    public String toString() {
        return "Nombre: " + getNombre()
                + " | Apellidos: " + getApellidos()
                + " | Correo: " + getCorreo()
                + " | Registrado: " + com.yolpactli.util.Fechas.formatear(getFechaRegistro());
    }
}
