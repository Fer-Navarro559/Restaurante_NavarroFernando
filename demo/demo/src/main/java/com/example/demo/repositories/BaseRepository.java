package com.example.demo.repositories;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.NoRepositoryBean;

/**
 * Interfaz base para todos los repositories.
 * @NoRepositoryBean evita que Spring intente instanciarla directamente.
 *
 * @param <T>  Tipo de la entidad
 * @param <ID> Tipo del identificador (generalmente Long)
 */
@NoRepositoryBean
public interface BaseRepository<T, ID> extends JpaRepository<T, ID> {
}
