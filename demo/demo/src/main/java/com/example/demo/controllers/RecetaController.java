package com.example.demo.controllers;

import com.example.demo.Services.RecetaService;
import com.example.demo.entities.Receta;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recetas")
public class RecetaController {

    private final RecetaService recetaService;

    public RecetaController(RecetaService recetaService) {
        this.recetaService = recetaService;
    }

    @PostMapping
    public ResponseEntity<Receta> crear(@RequestBody Receta receta) {
        return ResponseEntity.status(HttpStatus.CREATED).body(recetaService.guardar(receta));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Receta> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(recetaService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Receta>> listarTodas() {
        return ResponseEntity.ok(recetaService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Receta> actualizar(@PathVariable Long id,
                                             @RequestBody Receta receta) {
        receta.setId(id);
        return ResponseEntity.ok(recetaService.guardar(receta));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        recetaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/buscar")
    public ResponseEntity<Receta> buscarPorNombre(@RequestParam String nombre) {
        return recetaService.buscarPorNombre(nombre)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/buscar/contiene")
    public ResponseEntity<List<Receta>> buscarPorNombreContiene(@RequestParam String nombre) {
        return ResponseEntity.ok(recetaService.buscarPorNombreContiene(nombre));
    }
}
