package com.example.demo.repositories;

import com.example.demo.entities.Persona;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonaRepository extends BaseRepository<Persona, Long> {

    Optional<Persona> findByUsuario(String usuario);

    Optional<Persona> findByUsuarioAndContrasena(String usuario, String contrasena);

    Optional<Persona> findByCedula(String cedula);

    boolean existsByUsuario(String usuario);
}
