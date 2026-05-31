package com.example.demo.Services;

import java.util.List;

/**
 * Interfaz genérica base para todos los servicios.
 *
 * @param <T>  Tipo de la entidad
 * @param <ID> Tipo del identificador (generalmente Long)
 */
public interface BaseService<T, ID> {

    T guardar(T entity);

    T buscarPorId(ID id);

    List<T> listarTodos();

    void eliminar(ID id);
}
