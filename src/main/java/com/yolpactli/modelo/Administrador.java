package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.RolUsuario;

public class Administrador extends Usuario {

    public Administrador() {
    }

    public Administrador(String nombre, String apellidos, String correo, String passwordHash) {
        super(nombre, apellidos, correo, passwordHash, RolUsuario.ADMINISTRADOR);
    }

    @Override
    public String getDescripcionRol() {
        return "Administrador de la plataforma";
    }

    @Override
    public String toString() {
        return super.toString() + " | (Administrador)";
    }
}
