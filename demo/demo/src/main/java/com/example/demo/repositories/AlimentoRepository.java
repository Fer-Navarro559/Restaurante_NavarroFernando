package com.example.demo.repositories;


import com.example.demo.entities.Alimento;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AlimentoRepository extends BaseRepository<Alimento, Long> {

    List<Alimento> findByNombreContainingIgnoreCase(String nombre);

    List<Alimento> findByPrecioBetween(double precioMin, double precioMax);
}
