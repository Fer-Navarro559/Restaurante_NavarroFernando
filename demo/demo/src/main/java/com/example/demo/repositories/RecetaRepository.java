package com.example.demo.repositories;

import com.example.demo.entities.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RecetaRepository extends JpaRepository<Receta, Long> {

    List<Receta> findByNombreChef(Chef chef);

    Optional<Receta> findByNombreReceta(String nombreReceta);

    List<Receta> findByNombreRecetaContainingIgnoreCase(String nombre);
}
