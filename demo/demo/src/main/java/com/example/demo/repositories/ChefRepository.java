package com.example.demo.repositories;

import com.example.demo.entities.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChefRepository extends JpaRepository<Chef, Long> {

    List<Chef> findBySalarioGreaterThanEqual(double salarioMinimo);

    List<Chef> findByNombreContainingIgnoreCase(String nombre);
}