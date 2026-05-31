package com.example.demo.controllers;


import com.example.demo.Services.ClienteService;
import com.example.demo.entities.Cliente;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    private final ClienteService clienteService;

    public ClienteController(ClienteService clienteService) {
        this.clienteService = clienteService;
    }


    @PostMapping
    public ResponseEntity<Cliente> registrar(@RequestBody Cliente cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.guardar(cliente));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Cliente>> listarTodos() {
        return ResponseEntity.ok(clienteService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizar(@PathVariable Long id,
                                              @RequestBody Cliente cliente) {
        cliente.setId(id);
        return ResponseEntity.ok(clienteService.guardar(cliente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        clienteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Cliente>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(clienteService.buscarPorNombre(nombre));
    }


    @PutMapping("/{clienteId}/mesero/{meseroId}")
    public ResponseEntity<Cliente> asignarMesero(@PathVariable Long clienteId,
                                                 @PathVariable Long meseroId) {
        return ResponseEntity.ok(clienteService.asignarMesero(clienteId, meseroId));
    }

    @PostMapping("/{id}/reservar")
    public ResponseEntity<String> reservarMesa(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.reservarMesa(id));
    }

    @DeleteMapping("/{id}/reservar")
    public ResponseEntity<String> cancelarReservacion(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.cancelarReservacion(id));
    }
}
