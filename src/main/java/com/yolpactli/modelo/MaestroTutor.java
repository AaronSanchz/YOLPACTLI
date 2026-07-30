package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.RolUsuario;
import com.yolpactli.util.Validador;

public class MaestroTutor extends Usuario {

    private String numeroEmpleado;
    private String departamento;
    private String especialidad;
    private String telefonoContacto;

    public MaestroTutor() {
    }

    public MaestroTutor(String nombre, String apellidos, String correo, String passwordHash,
                         String numeroEmpleado, String departamento) {
        super(nombre, apellidos, correo, passwordHash, RolUsuario.MAESTRO_TUTOR);
        setNumeroEmpleado(numeroEmpleado);
        setDepartamento(departamento);
    }

    @Override
    public String getDescripcionRol() {
        return "Maestro tutor del departamento de " + getDepartamento();
    }

    public String getNumeroEmpleado() {
        return numeroEmpleado == null ? "" : numeroEmpleado.trim().toUpperCase();
    }

    public String getDepartamento() {
        return departamento;
    }

    public String getEspecialidad() {
        return especialidad == null ? "No especificada" : especialidad;
    }

    public String getTelefonoContacto() {
        return telefonoContacto == null ? "No registrado" : telefonoContacto;
    }

    public void setNumeroEmpleado(String numeroEmpleado) {
        Validador.validarNoVacio(numeroEmpleado, "numero de empleado");
        this.numeroEmpleado = numeroEmpleado.trim();
    }

    public void setDepartamento(String departamento) {
        Validador.validarNoVacio(departamento, "departamento");
        this.departamento = departamento.trim();
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public void setTelefonoContacto(String telefonoContacto) {
        if (telefonoContacto != null && !telefonoContacto.isEmpty()
                && !telefonoContacto.matches("\\d{7,15}")) {
            throw new IllegalArgumentException("El telefono debe contener solo digitos (7 a 15)");
        }
        this.telefonoContacto = telefonoContacto;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | No. empleado: " + getNumeroEmpleado()
                + " | Departamento: " + getDepartamento()
                + " | Especialidad: " + getEspecialidad();
    }
}
