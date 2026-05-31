package com.example.demo.Services;


import com.example.demo.entities.*;

import java.util.List;

public interface DespensaService extends BaseService<Despensa, Long> {

    Ingrediente agregarIngrediente(Long despensaId, Ingrediente ingrediente);

    void eliminarIngrediente(Long despensaId, Long ingredienteId);

    Ingrediente actualizarStock(Long ingredienteId, int nuevoStock);

    List<Ingrediente> listarIngredientes(Long despensaId);
}
