package com.example.demo.repositories;

import com.example.demo.entities.Ingrediente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {

    List<Ingrediente> findByDescripcionContainingIgnoreCase(String descripcion);

    List<Ingrediente> findByCantidadStockLessThan(int cantidad);

    List<Ingrediente> findByCantidadStockGreaterThan(int cantidad);
}
