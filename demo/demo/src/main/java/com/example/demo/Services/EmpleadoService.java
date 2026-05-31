package com.example.demo.Services;
import com.example.demo.entities.*;

import java.time.LocalTime;
import java.util.List;

public interface EmpleadoService extends BaseService<Empleado, Long> {

    Empleado registrarEntrada(Long id, LocalTime hora);

    Empleado registrarSalida(Long id, LocalTime hora);

    List<Empleado> buscarPorNombre(String nombre);
}
