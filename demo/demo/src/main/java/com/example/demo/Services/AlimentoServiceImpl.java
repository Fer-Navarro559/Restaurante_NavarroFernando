package com.example.demo.Services;


import com.example.demo.entities.Alimento;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class AlimentoServiceImpl implements AlimentoService {

    private final AlimentoRepository alimentoRepository;

    public AlimentoServiceImpl(AlimentoRepository alimentoRepository) {
        this.alimentoRepository = alimentoRepository;
    }

    @Override
    public Alimento guardar(Alimento alimento) {
        return alimentoRepository.save(alimento);
    }

    @Override
    public Alimento buscarPorId(Long id) {
        return alimentoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Alimento no encontrado con id: " + id));
    }

    @Override
    public List<Alimento> listarTodos() {
        return alimentoRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        alimentoRepository.deleteById(id);
    }

    @Override
    public List<Alimento> buscarPorNombre(String nombre) {
        return alimentoRepository.findByNombreContainingIgnoreCase(nombre);
    }

    @Override
    public List<Alimento> buscarPorRangoPrecio(double precioMin, double precioMax) {
        return alimentoRepository.findByPrecioBetween(precioMin, precioMax);
    }
}
