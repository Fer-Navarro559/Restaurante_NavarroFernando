package com.example.demo.controllers;


import com.example.demo.Services.ChefService;
import com.example.demo.entities.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/chefs")
public class ChefController {

    private final ChefService chefService;

    public ChefController(ChefService chefService) {
        this.chefService = chefService;
    }


    @PostMapping
    public ResponseEntity<Chef> crear(@RequestBody Chef chef) {
        return ResponseEntity.status(HttpStatus.CREATED).body(chefService.guardar(chef));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Chef> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(chefService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Chef>> listarTodos() {
        return ResponseEntity.ok(chefService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Chef> actualizar(@PathVariable Long id,
                                           @RequestBody Chef chef) {
        chef.setId(id);
        return ResponseEntity.ok(chefService.guardar(chef));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        chefService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Chef>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(chefService.buscarPorNombre(nombre));
    }


    @GetMapping("/{id}/recetas")
    public ResponseEntity<List<Receta>> listarRecetas(@PathVariable Long id) {
        return ResponseEntity.ok(chefService.listarRecetasPorChef(id));
    }
}
