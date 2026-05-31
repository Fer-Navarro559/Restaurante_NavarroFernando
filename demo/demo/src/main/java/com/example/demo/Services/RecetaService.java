package com.example.demo.Services;

import com.example.demo.entities.*;

import java.util.List;
import java.util.Optional;

public interface RecetaService extends BaseService<Receta, Long> {

    List<Receta> listarPorChef(Chef chef);

    Optional<Receta> buscarPorNombre(String nombreReceta);

    List<Receta> buscarPorNombreContiene(String nombre);
}
