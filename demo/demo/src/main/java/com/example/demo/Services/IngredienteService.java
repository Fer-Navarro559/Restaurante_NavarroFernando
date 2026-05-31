package com.example.demo.Services;

import com.example.demo.entities.*;

import java.util.List;

public interface IngredienteService extends BaseService<Ingrediente, Long> {

    List<Ingrediente> buscarPorDescripcion(String descripcion);

    List<Ingrediente> listarConStockBajo(int cantidadMinima);

    List<Ingrediente> listarConStockSuficiente(int cantidadMinima);
}