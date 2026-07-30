package com.yolpactli.modelo;

import com.yolpactli.modelo.enums.RolUsuario;
import com.yolpactli.util.Validador;

public class Alumno extends Usuario {

    private String matricula;
    private String carrera;
    private int cuatrimestre;
    private int edad;
    private String genero;
    private String contactoEmergencia;
    private String tipoSangre;

    public Alumno() {
    }

    public Alumno(String nombre, String apellidos, String correo, String passwordHash,
                   String matricula, String carrera, int cuatrimestre) {
        super(nombre, apellidos, correo, passwordHash, RolUsuario.ALUMNO);
        setMatricula(matricula);
        setCarrera(carrera);
        setCuatrimestre(cuatrimestre);
    }

    @Override
    public String getDescripcionRol() {
        return "Alumno de " + getCarrera() + ", cuatrimestre " + getCuatrimestre();
    }

    // ---------- Getters ----------

    public String getMatricula() {
        return matricula == null ? "" : matricula.trim().toUpperCase();
    }

    public String getCarrera() {
        return carrera;
    }

    public int getCuatrimestre() {
        return cuatrimestre;
    }

    public int getEdad() {
        return edad;
    }

    public String getGenero() {
        return genero;
    }

    public String getContactoEmergencia() {
        return contactoEmergencia;
    }

    public String getTipoSangre() {
        return tipoSangre == null ? "No especificado" : tipoSangre.trim().toUpperCase();
    }

    // ---------- Setters con validaciones ----------

    public void setMatricula(String matricula) {
        Validador.validarNoVacio(matricula, "matricula");
        this.matricula = matricula.trim();
    }

    public void setCarrera(String carrera) {
        Validador.validarNoVacio(carrera, "carrera");
        this.carrera = carrera.trim();
    }

    public void setCuatrimestre(int cuatrimestre) {
        Validador.validarRango(cuatrimestre, 1, 12, "cuatrimestre");
        this.cuatrimestre = cuatrimestre;
    }

    public void setEdad(int edad) {
        // 0 se acepta como "no especificada" (la columna es opcional en la BD)
        if (edad != 0) {
            Validador.validarRango(edad, 15, 90, "edad");
        }
        this.edad = edad;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public void setContactoEmergencia(String contactoEmergencia) {
        this.contactoEmergencia = contactoEmergencia;
    }

    public void setTipoSangre(String tipoSangre) {
        this.tipoSangre = tipoSangre;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Matricula: " + getMatricula()
                + " | Carrera: " + getCarrera()
                + " | Cuatrimestre: " + getCuatrimestre()
                + " | Edad: " + getEdad()
                + " | Tipo de sangre: " + getTipoSangre();
    }
}
