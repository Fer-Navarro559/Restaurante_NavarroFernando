package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class DespensaServiceImpl implements DespensaService {

    private final DespensaRepository despensaRepository;
    private final IngredienteRepository ingredienteRepository;

    public DespensaServiceImpl(DespensaRepository despensaRepository,
                               IngredienteRepository ingredienteRepository) {
        this.despensaRepository    = despensaRepository;
        this.ingredienteRepository = ingredienteRepository;
    }

    @Override
    public Despensa guardar(Despensa despensa) {
        return despensaRepository.save(despensa);
    }

    @Override
    public Despensa buscarPorId(Long id) {
        return despensaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Despensa no encontrada con id: " + id));
    }

    @Override
    public List<Despensa> listarTodos() {
        return despensaRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        despensaRepository.deleteById(id);
    }

    @Override
    public Ingrediente agregarIngrediente(Long despensaId, Ingrediente ingrediente) {
        Despensa despensa = buscarPorId(despensaId);
        Ingrediente guardado = ingredienteRepository.save(ingrediente);
        despensa.getMisIngredientes().add(guardado);
        despensaRepository.save(despensa);
        return guardado;
    }

    @Override
    public void eliminarIngrediente(Long despensaId, Long ingredienteId) {
        Despensa despensa = buscarPorId(despensaId);
        despensa.getMisIngredientes().removeIf(i -> i.getId().equals(ingredienteId));
        despensaRepository.save(despensa);
    }

    @Override
    public Ingrediente actualizarStock(Long ingredienteId, int nuevoStock) {
        Ingrediente ingrediente = ingredienteRepository.findById(ingredienteId)
                .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado con id: " + ingredienteId));
        ingrediente.setCantidadStock(nuevoStock);
        return ingredienteRepository.save(ingrediente);
    }

    @Override
    public List<Ingrediente> listarIngredientes(Long despensaId) {
        return buscarPorId(despensaId).getMisIngredientes();
    }
}
