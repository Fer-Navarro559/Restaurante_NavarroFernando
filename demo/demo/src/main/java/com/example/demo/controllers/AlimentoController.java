package com.example.demo.controllers;

import com.example.demo.Services.AlimentoService;
import com.example.demo.entities.Alimento;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/alimentos")
public class AlimentoController {

    private final AlimentoService alimentoService;

    public AlimentoController(AlimentoService alimentoService) {
        this.alimentoService = alimentoService;
    }

    @PostMapping
    public ResponseEntity<Alimento> crear(@RequestBody Alimento alimento) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alimentoService.guardar(alimento));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Alimento> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(alimentoService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Alimento>> listarTodos() {
        return ResponseEntity.ok(alimentoService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Alimento> actualizar(@PathVariable Long id,
                                               @RequestBody Alimento alimento) {
        alimento.setId(id);
        return ResponseEntity.ok(alimentoService.guardar(alimento));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        alimentoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/buscar")
    public ResponseEntity<List<Alimento>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(alimentoService.buscarPorNombre(nombre));
    }

    @GetMapping("/precio")
    public ResponseEntity<List<Alimento>> buscarPorRangoPrecio(@RequestParam double min,
                                                               @RequestParam double max) {
        return ResponseEntity.ok(alimentoService.buscarPorRangoPrecio(min, max));
    }
}
