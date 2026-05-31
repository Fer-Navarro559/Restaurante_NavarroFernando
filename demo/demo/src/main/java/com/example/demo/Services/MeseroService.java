package com.example.demo.Services;


import com.example.demo.entities.*;

import java.util.List;

public interface MeseroService extends BaseService<Mesero, Long> {

    Pedido tomarPedido(Long clienteId, Long meseroId, List<Long> alimentoIds);

    Pedido modificarPedido(Long pedidoId, List<Long> nuevosAlimentoIds);

    Pedido cancelarPedido(Long pedidoId);

    Pedido entregarPedido(Long pedidoId);

    List<Mesero> buscarPorNombre(String nombre);
}
