package com.example.demo.Services;

import com.example.demo.entities.*;

import java.util.Optional;

public interface PersonaService extends BaseService<Persona, Long> {

    Optional<Persona> iniciarSesion(String usuario, String contrasena);

    Persona restablecerContrasena(Long id);

    Persona cambiarContrasena(Long id, String nuevaContrasena);

    Optional<Persona> buscarPorUsuario(String usuario);
}