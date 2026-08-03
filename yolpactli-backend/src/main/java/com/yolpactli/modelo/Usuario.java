package com.yolpactli.modelo;

import com.yolpactli.interfaces.Autenticable;
import com.yolpactli.modelo.enums.RolUsuario;
import com.yolpactli.util.Validador;

public class Usuario extends Persona implements Autenticable {

    private String passwordHash;
    private RolUsuario rol;
    private boolean activo;
    private boolean verificado;

    public Usuario() {
    }

    public Usuario(String nombre, String apellidos, String correo,
                    String passwordHash, RolUsuario rol) {
        super(nombre, apellidos, correo);
        setPasswordHash(passwordHash);
        setRol(rol);
        setActivo(true);
        setVerificado(false);
    }

    @Override
    public String getDescripcionRol() {
        return "Usuario con rol: " + getRol();
    }

    @Override
    public boolean iniciarSesion() {
        try {
            return isActivo() && isVerificado();
        } catch (Exception e) {
            // Manejo de errores: si algo falla al evaluar el estado de la cuenta,
            // se niega el acceso en vez de dejar la excepcion sin controlar.
            return false;
        }
    }

    // ---------- Getters ----------
    // String -> formateado; boolean/enum -> tipo crudo (los necesita el DAO tal cual)

    public String getPasswordHash() {
        return passwordHash;
    }

    public RolUsuario getRol() {
        return rol;
    }

    public boolean isActivo() {
        return activo;
    }

    public boolean isVerificado() {
        return verificado;
    }

    // ---------- Setters con validaciones ----------

    public void setPasswordHash(String passwordHash) {
        Validador.validarNoVacio(passwordHash, "password");
        this.passwordHash = passwordHash;
    }

    public void setRol(RolUsuario rol) {
        if (rol == null) {
            throw new IllegalArgumentException("El rol del usuario es obligatorio");
        }
        this.rol = rol;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void setVerificado(boolean verificado) {
        this.verificado = verificado;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Rol: " + getRol()
                + " | Activo: " + (isActivo() ? "Si" : "No")
                + " | Verificado: " + (isVerificado() ? "Si" : "No");
    }
}
