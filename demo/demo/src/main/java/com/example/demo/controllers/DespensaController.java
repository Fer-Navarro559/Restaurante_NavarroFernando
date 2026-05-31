package com.example.demo.controllers;

import com.example.demo.Services.DespensaService;
import com.example.demo.entities.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/despensas")
public class DespensaController {

    private final DespensaService despensaService;

    public DespensaController(DespensaService despensaService) {
        this.despensaService = despensaService;
    }


    @PostMapping
    public ResponseEntity<Despensa> crear(@RequestBody Despensa despensa) {
        return ResponseEntity.status(HttpStatus.CREATED).body(despensaService.guardar(despensa));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Despensa> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(despensaService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Despensa>> listarTodas() {
        return ResponseEntity.ok(despensaService.listarTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        despensaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/{id}/ingredientes")
    public ResponseEntity<List<Ingrediente>> listarIngredientes(@PathVariable Long id) {
        return ResponseEntity.ok(despensaService.listarIngredientes(id));
    }

    @PostMapping("/{despensaId}/ingredientes")
    public ResponseEntity<Ingrediente> agregarIngrediente(@PathVariable Long despensaId,
                                                          @RequestBody Ingrediente ingrediente) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(despensaService.agregarIngrediente(despensaId, ingrediente));
    }

    @DeleteMapping("/{despensaId}/ingredientes/{ingredienteId}")
    public ResponseEntity<Void> eliminarIngrediente(@PathVariable Long despensaId,
                                                    @PathVariable Long ingredienteId) {
        despensaService.eliminarIngrediente(despensaId, ingredienteId);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/ingredientes/{ingredienteId}/stock")
    public ResponseEntity<Ingrediente> actualizarStock(@PathVariable Long ingredienteId,
                                                       @RequestParam int nuevoStock) {
        return ResponseEntity.ok(despensaService.actualizarStock(ingredienteId, nuevoStock));
    }
}
