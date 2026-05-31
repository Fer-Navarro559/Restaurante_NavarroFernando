package com.example.demo.controllers;

import com.example.demo.Services.IngredienteService;
import com.example.demo.entities.Ingrediente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ingredientes")
public class IngredienteController {

    private final IngredienteService ingredienteService;

    public IngredienteController(IngredienteService ingredienteService) {
        this.ingredienteService = ingredienteService;
    }


    @PostMapping
    public ResponseEntity<Ingrediente> crear(@RequestBody Ingrediente ingrediente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ingredienteService.guardar(ingrediente));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Ingrediente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(ingredienteService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Ingrediente>> listarTodos() {
        return ResponseEntity.ok(ingredienteService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Ingrediente> actualizar(@PathVariable Long id,
                                                  @RequestBody Ingrediente ingrediente) {
        ingrediente.setId(id);
        return ResponseEntity.ok(ingredienteService.guardar(ingrediente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        ingredienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/buscar")
    public ResponseEntity<List<Ingrediente>> buscarPorDescripcion(@RequestParam String descripcion) {
        return ResponseEntity.ok(ingredienteService.buscarPorDescripcion(descripcion));
    }

    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Ingrediente>> listarConStockBajo(@RequestParam int cantidad) {
        return ResponseEntity.ok(ingredienteService.listarConStockBajo(cantidad));
    }

    @GetMapping("/stock-suficiente")
    public ResponseEntity<List<Ingrediente>> listarConStockSuficiente(@RequestParam int cantidad) {
        return ResponseEntity.ok(ingredienteService.listarConStockSuficiente(cantidad));
    }
}
