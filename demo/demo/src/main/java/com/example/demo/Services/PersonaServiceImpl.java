package com.example.demo.Services;


import com.example.demo.entities.Persona;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository personaRepository;

    public PersonaServiceImpl(PersonaRepository personaRepository) {
        this.personaRepository = personaRepository;
    }

    @Override
    public Persona guardar(Persona persona) {
        return personaRepository.save(persona);
    }

    @Override
    public Persona buscarPorId(Long id) {
        return personaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + id));
    }

    @Override
    public List<Persona> listarTodos() {
        return personaRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        personaRepository.deleteById(id);
    }

    @Override
    public Optional<Persona> iniciarSesion(String usuario, String contrasena) {
        return personaRepository.findByUsuarioAndContrasena(usuario, contrasena);
    }

    @Override
    public Persona restablecerContrasena(Long id) {
        Persona persona = buscarPorId(id);
        persona.restablecerContrasena();
        return personaRepository.save(persona);
    }

    @Override
    public Persona cambiarContrasena(Long id, String nuevaContrasena) {
        Persona persona = buscarPorId(id);
        persona.setContrasena(nuevaContrasena);
        return personaRepository.save(persona);
    }

    @Override
    public Optional<Persona> buscarPorUsuario(String usuario) {
        return personaRepository.findByUsuario(usuario);
    }
}
