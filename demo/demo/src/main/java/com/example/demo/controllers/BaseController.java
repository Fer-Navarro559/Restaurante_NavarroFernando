package com.example.demo.controllers;


import org.springframework.http.ResponseEntity;
import java.util.List;

/**
 * Interfaz base para todos los controllers.
 * Los métodos crear, buscarPorId y listarTodos son obligatorios.
 * actualizar y eliminar tienen implementación default para controllers
 * que manejan estas operaciones de forma personalizada.
 *
 * @param <T>  Tipo de la entidad
 * @param <ID> Tipo del identificador (generalmente Long)
 */
public interface BaseController<T, ID> {

    ResponseEntity<T> crear(T entity);

    ResponseEntity<T> buscarPorId(ID id);

    ResponseEntity<List<T>> listarTodos();

    default ResponseEntity<T> actualizar(ID id, T entity) {
        throw new UnsupportedOperationException("Este controller no soporta actualización genérica");
    }

    default ResponseEntity<Void> eliminar(ID id) {
        throw new UnsupportedOperationException("Este controller no soporta eliminación genérica");
    }
}
