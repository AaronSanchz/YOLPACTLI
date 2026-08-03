package com.yolpactli.interfaces;

/**
 * Contrato generico de operaciones basicas de persistencia.
 * Lo implementaran las clases DAO, no las clases del modelo.
 *
 * @param <T> tipo de entidad (ej. Alumno, RegistroEmocional, etc.)
 */
public interface CRUD<T> {
    void insertar(T entidad);
    void actualizar(T entidad);
    void eliminar(int id);
    T consultarPorId(int id);
}
