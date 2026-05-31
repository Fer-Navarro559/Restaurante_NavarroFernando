package com.example.demo.Services;


import com.example.demo.entities.Pedido;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class PedidoServiceImpl implements PedidoService {

    private final PedidoRepository pedidoRepository;

    public PedidoServiceImpl(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    @Override
    public Pedido guardar(Pedido pedido) {
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + id));
    }

    @Override
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        pedidoRepository.deleteById(id);
    }

    @Override
    public List<Pedido> listarActivos() {
        return pedidoRepository.findByEstado(true);
    }

    @Override
    public List<Pedido> listarPorCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    @Override
    public List<Pedido> listarPorMesero(Long meseroId) {
        return pedidoRepository.findByMeseroId(meseroId);
    }

    @Override
    public List<Pedido> listarPorRangoFechas(LocalDate desde, LocalDate hasta) {
        return pedidoRepository.findByFechaPedidoBetween(desde, hasta);
    }

    @Override
    public double calcularTotalVentas() {
        return pedidoRepository.findAll()
                .stream()
                .mapToDouble(Pedido::getPrecioTotalPedido)
                .sum();
    }
}
