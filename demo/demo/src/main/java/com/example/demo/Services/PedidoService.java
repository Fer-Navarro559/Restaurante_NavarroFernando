package com.example.demo.Services;

import com.example.demo.entities.*;

import java.time.LocalDate;
import java.util.List;

public interface PedidoService extends BaseService<Pedido, Long> {

    List<Pedido> listarActivos();

    List<Pedido> listarPorCliente(Long clienteId);

    List<Pedido> listarPorMesero(Long meseroId);

    List<Pedido> listarPorRangoFechas(LocalDate desde, LocalDate hasta);

    double calcularTotalVentas();
}