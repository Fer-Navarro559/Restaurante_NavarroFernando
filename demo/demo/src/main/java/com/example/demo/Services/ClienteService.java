package com.example.demo.Services;

import com.example.demo.entities.Cliente;

import java.util.List;

public interface ClienteService extends BaseService<Cliente, Long> {

    Cliente asignarMesero(Long clienteId, Long meseroId);

    String reservarMesa(Long clienteId);

    String cancelarReservacion(Long clienteId);

    List<Cliente> buscarPorNombre(String nombre);
}
