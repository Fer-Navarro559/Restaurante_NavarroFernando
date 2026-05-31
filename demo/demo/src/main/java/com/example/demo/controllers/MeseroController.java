package com.example.demo.controllers;

import com.example.demo.Services.MeseroService;
import com.example.demo.entities.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/meseros")
public class MeseroController {

    private final MeseroService meseroService;

    public MeseroController(MeseroService meseroService) {
        this.meseroService = meseroService;
    }

    @PostMapping
    public ResponseEntity<Mesero> crear(@RequestBody Mesero mesero) {
        return ResponseEntity.status(HttpStatus.CREATED).body(meseroService.guardar(mesero));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mesero> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(meseroService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Mesero>> listarTodos() {
        return ResponseEntity.ok(meseroService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mesero> actualizar(@PathVariable Long id,
                                             @RequestBody Mesero mesero) {
        mesero.setId(id);
        return ResponseEntity.ok(meseroService.guardar(mesero));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        meseroService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Mesero>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(meseroService.buscarPorNombre(nombre));
    }


    @PostMapping("/pedidos")
    public ResponseEntity<Pedido> tomarPedido(@RequestParam Long clienteId,
                                              @RequestParam Long meseroId,
                                              @RequestBody List<Long> alimentoIds) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(meseroService.tomarPedido(clienteId, meseroId, alimentoIds));
    }

    @PutMapping("/pedidos/{pedidoId}")
    public ResponseEntity<Pedido> modificarPedido(@PathVariable Long pedidoId,
                                                  @RequestBody List<Long> nuevosAlimentoIds) {
        return ResponseEntity.ok(meseroService.modificarPedido(pedidoId, nuevosAlimentoIds));
    }

    @PutMapping("/pedidos/{pedidoId}/cancelar")
    public ResponseEntity<Pedido> cancelarPedido(@PathVariable Long pedidoId) {
        return ResponseEntity.ok(meseroService.cancelarPedido(pedidoId));
    }

    @PutMapping("/pedidos/{pedidoId}/entregar")
    public ResponseEntity<Pedido> entregarPedido(@PathVariable Long pedidoId) {
        return ResponseEntity.ok(meseroService.entregarPedido(pedidoId));
    }
}
