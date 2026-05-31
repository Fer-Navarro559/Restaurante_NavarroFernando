package com.example.demo.Services;

import com.example.demo.entities.Alimento;

import java.util.List;

public interface AlimentoService extends BaseService<Alimento, Long> {

    List<Alimento> buscarPorNombre(String nombre);

    List<Alimento> buscarPorRangoPrecio(double precioMin, double precioMax);
}