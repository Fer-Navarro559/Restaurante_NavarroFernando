package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class IngredienteServiceImpl implements IngredienteService {

    private final IngredienteRepository ingredienteRepository;

    public IngredienteServiceImpl(IngredienteRepository ingredienteRepository) {
        this.ingredienteRepository = ingredienteRepository;
    }

    @Override
    public Ingrediente guardar(Ingrediente ingrediente) {
        return ingredienteRepository.save(ingrediente);
    }

    @Override
    public Ingrediente buscarPorId(Long id) {
        return ingredienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado con id: " + id));
    }

    @Override
    public List<Ingrediente> listarTodos() {
        return ingredienteRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        ingredienteRepository.deleteById(id);
    }

    @Override
    public List<Ingrediente> buscarPorDescripcion(String descripcion) {
        return ingredienteRepository.findByDescripcionContainingIgnoreCase(descripcion);
    }

    @Override
    public List<Ingrediente> listarConStockBajo(int cantidadMinima) {
        return ingredienteRepository.findByCantidadStockLessThan(cantidadMinima);
    }

    @Override
    public List<Ingrediente> listarConStockSuficiente(int cantidadMinima) {
        return ingredienteRepository.findByCantidadStockGreaterThan(cantidadMinima);
    }
}
