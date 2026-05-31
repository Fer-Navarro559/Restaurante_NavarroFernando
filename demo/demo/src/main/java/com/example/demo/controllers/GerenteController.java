package com.example.demo.controllers;

import com.example.demo.Services.GerenteService;
import com.example.demo.entities.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/gerentes")
public class GerenteController implements BaseController<Gerente, Long> {

    private final GerenteService gerenteService;

    public GerenteController(GerenteService gerenteService) {
        this.gerenteService = gerenteService;
    }


    @PostMapping
    public ResponseEntity<Gerente> crear(@RequestBody Gerente gerente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gerenteService.guardar(gerente));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Gerente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(gerenteService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Gerente>> listarTodos() {
        return ResponseEntity.ok(gerenteService.listarTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        gerenteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }


    @PostMapping("/empleados")
    public ResponseEntity<Empleado> agregarEmpleado(@RequestBody Empleado empleado) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gerenteService.agregarEmpleado(empleado));
    }

    @DeleteMapping("/empleados/{empleadoId}")
    public ResponseEntity<Void> borrarEmpleado(@PathVariable Long empleadoId) {
        gerenteService.borrarEmpleado(empleadoId);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/empleados")
    public ResponseEntity<Empleado> modificarEmpleado(@RequestBody Empleado empleado) {
        return ResponseEntity.ok(gerenteService.modificarEmpleado(empleado));
    }

    @PostMapping("/meseros")
    public ResponseEntity<Mesero> agregarMesero(@RequestBody Mesero mesero) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gerenteService.agregarMesero(mesero));
    }

    @PostMapping("/chefs")
    public ResponseEntity<Chef> agregarChef(@RequestBody Chef chef) {
        return ResponseEntity.status(HttpStatus.CREATED).body(gerenteService.agregarChef(chef));
    }


    @GetMapping("/pedidos")
    public ResponseEntity<List<Pedido>> visualizarPedidos() {
        return ResponseEntity.ok(gerenteService.visualizarPedidos());
    }


    @PostMapping("/despensa/{despensaId}/ingredientes")
    public ResponseEntity<Ingrediente> agregarItemDespensa(@PathVariable Long despensaId,
                                                           @RequestBody Ingrediente ingrediente) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(gerenteService.agregarItemDespensa(despensaId, ingrediente));
    }

    @DeleteMapping("/despensa/{despensaId}/ingredientes/{ingredienteId}")
    public ResponseEntity<Void> eliminarItemDespensa(@PathVariable Long despensaId,
                                                     @PathVariable Long ingredienteId) {
        gerenteService.eliminarItemDespensa(despensaId, ingredienteId);
        return ResponseEntity.noContent().build();
    }


    @GetMapping("/empleados/{empleadoId}/pago")
    public ResponseEntity<String> generarPagoEmpleado(@PathVariable Long empleadoId) {
        return ResponseEntity.ok(gerenteService.generarPagoEmpleado(empleadoId));
    }
}
