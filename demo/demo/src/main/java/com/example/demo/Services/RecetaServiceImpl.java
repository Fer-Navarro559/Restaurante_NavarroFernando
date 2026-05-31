package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RecetaServiceImpl implements RecetaService {

    private final RecetaRepository recetaRepository;

    public RecetaServiceImpl(RecetaRepository recetaRepository) {
        this.recetaRepository = recetaRepository;
    }

    @Override
    public Receta guardar(Receta receta) {
        return recetaRepository.save(receta);
    }

    @Override
    public Receta buscarPorId(Long id) {
        return recetaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Receta no encontrada con id: " + id));
    }

    @Override
    public List<Receta> listarTodos() {
        return recetaRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        recetaRepository.deleteById(id);
    }

    @Override
    public List<Receta> listarPorChef(Chef chef) {
        return recetaRepository.findByNombreChef(chef);
    }

    @Override
    public Optional<Receta> buscarPorNombre(String nombreReceta) {
        return recetaRepository.findByNombreReceta(nombreReceta);
    }

    @Override
    public List<Receta> buscarPorNombreContiene(String nombre) {
        return recetaRepository.findByNombreRecetaContainingIgnoreCase(nombre);
    }
}
