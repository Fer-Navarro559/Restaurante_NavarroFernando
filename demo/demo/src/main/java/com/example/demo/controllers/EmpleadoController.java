package com.example.demo.controllers;


import com.example.demo.Services.EmpleadoService;
import com.example.demo.entities.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalTime;
import java.util.List;

@RestController
@RequestMapping("/api/empleados")
public class EmpleadoController implements BaseController<Empleado, Long> {

    private final EmpleadoService empleadoService;

    public EmpleadoController(EmpleadoService empleadoService) {
        this.empleadoService = empleadoService;
    }


    @PostMapping
    public ResponseEntity<Empleado> crear(@RequestBody Empleado empleado) {
        return ResponseEntity.status(HttpStatus.CREATED).body(empleadoService.guardar(empleado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Empleado> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(empleadoService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Empleado>> listarTodos() {
        return ResponseEntity.ok(empleadoService.listarTodos());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Empleado> actualizar(@PathVariable Long id,
                                               @RequestBody Empleado empleado) {
        empleado.setId(id);
        return ResponseEntity.ok(empleadoService.guardar(empleado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        empleadoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/buscar")
    public ResponseEntity<List<Empleado>> buscarPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(empleadoService.buscarPorNombre(nombre));
    }


    @PutMapping("/{id}/entrada")
    public ResponseEntity<Empleado> registrarEntrada(@PathVariable Long id,
                                                     @RequestParam String hora) {
        return ResponseEntity.ok(empleadoService.registrarEntrada(id, LocalTime.parse(hora)));
    }

    @PutMapping("/{id}/salida")
    public ResponseEntity<Empleado> registrarSalida(@PathVariable Long id,
                                                    @RequestParam String hora) {
        return ResponseEntity.ok(empleadoService.registrarSalida(id, LocalTime.parse(hora)));
    }
}
