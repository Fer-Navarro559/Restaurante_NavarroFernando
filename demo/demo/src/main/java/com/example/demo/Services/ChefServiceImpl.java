package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ChefServiceImpl implements ChefService {

    private final ChefRepository chefRepository;
    private final RecetaRepository recetaRepository;

    public ChefServiceImpl(ChefRepository chefRepository,
                           RecetaRepository recetaRepository) {
        this.chefRepository   = chefRepository;
        this.recetaRepository = recetaRepository;
    }

    @Override
    public Chef guardar(Chef chef) {
        return chefRepository.save(chef);
    }

    @Override
    public Chef buscarPorId(Long id) {
        return chefRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Chef no encontrado con id: " + id));
    }

    @Override
    public List<Chef> listarTodos() {
        return chefRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        chefRepository.deleteById(id);
    }

    @Override
    public List<Receta> listarRecetasPorChef(Long chefId) {
        Chef chef = buscarPorId(chefId);
        return recetaRepository.findByNombreChef(chef);
    }

    @Override
    public List<Chef> buscarPorNombre(String nombre) {
        return chefRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
