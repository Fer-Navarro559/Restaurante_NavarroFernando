package com.example.demo.Services;

import com.example.demo.entities.*;

import java.util.List;

public interface ChefService extends BaseService<Chef, Long> {

    List<Receta> listarRecetasPorChef(Long chefId);

    List<Chef> buscarPorNombre(String nombre);
}
