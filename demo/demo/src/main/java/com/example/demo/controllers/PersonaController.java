package com.example.demo.controllers;

import com.example.demo.Services.PersonaService;
import com.example.demo.entities.Persona;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> iniciarSesion(@RequestParam String usuario,
                                           @RequestParam String contrasena) {
        Optional<Persona> persona = personaService.iniciarSesion(usuario, contrasena);
        return persona.map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(401).build());
    }

    @PutMapping("/{id}/restablecer-contrasena")
    public ResponseEntity<Persona> restablecerContrasena(@PathVariable Long id) {
        return ResponseEntity.ok(personaService.restablecerContrasena(id));
    }

    @PutMapping("/{id}/cambiar-contrasena")
    public ResponseEntity<Persona> cambiarContrasena(@PathVariable Long id,
                                                     @RequestParam String nuevaContrasena) {
        return ResponseEntity.ok(personaService.cambiarContrasena(id, nuevaContrasena));
    }
}
