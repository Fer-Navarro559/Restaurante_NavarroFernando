package com.example.demo.controllers;


import com.example.demo.Services.MenuService;
import com.example.demo.entities.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/menus")
public class MenuController {

    private final MenuService menuService;

    public MenuController(MenuService menuService) {
        this.menuService = menuService;
    }

    @PostMapping
    public ResponseEntity<Menu> crear(@RequestBody Menu menu) {
        return ResponseEntity.status(HttpStatus.CREATED).body(menuService.guardar(menu));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Menu> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(menuService.buscarPorId(id));
    }

    @GetMapping
    public ResponseEntity<List<Menu>> listarTodos() {
        return ResponseEntity.ok(menuService.listarTodos());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        menuService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{menuId}/alimentos")
    public ResponseEntity<Menu> agregarAlimento(@PathVariable Long menuId,
                                                @RequestBody Alimento alimento) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(menuService.agregarAlimento(menuId, alimento));
    }

    @DeleteMapping("/{menuId}/alimentos/{alimentoId}")
    public ResponseEntity<Menu> eliminarAlimento(@PathVariable Long menuId,
                                                 @PathVariable Long alimentoId) {
        return ResponseEntity.ok(menuService.eliminarAlimento(menuId, alimentoId));
    }
}
