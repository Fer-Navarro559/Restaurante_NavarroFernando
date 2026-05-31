package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Service
@Transactional
public class MeseroServiceImpl implements MeseroService {

    private final MeseroRepository meseroRepository;
    private final PedidoRepository pedidoRepository;
    private final ClienteRepository clienteRepository;
    private final AlimentoRepository alimentoRepository;

    public MeseroServiceImpl(MeseroRepository meseroRepository,
                             PedidoRepository pedidoRepository,
                             ClienteRepository clienteRepository,
                             AlimentoRepository alimentoRepository) {
        this.meseroRepository   = meseroRepository;
        this.pedidoRepository   = pedidoRepository;
        this.clienteRepository  = clienteRepository;
        this.alimentoRepository = alimentoRepository;
    }

    @Override
    public Mesero guardar(Mesero mesero) {
        return meseroRepository.save(mesero);
    }

    @Override
    public Mesero buscarPorId(Long id) {
        return meseroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesero no encontrado con id: " + id));
    }

    @Override
    public List<Mesero> listarTodos() {
        return meseroRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        meseroRepository.deleteById(id);
    }

    @Override
    public Pedido tomarPedido(Long clienteId, Long meseroId, List<Long> alimentoIds) {
        Cliente cliente = clienteRepository.findById(clienteId)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + clienteId));
        Mesero mesero = buscarPorId(meseroId);
        List<Alimento> alimentos = alimentoRepository.findAllById(alimentoIds);
        double total = alimentos.stream().mapToDouble(Alimento::getPrecio).sum();
        Pedido pedido = new Pedido(cliente, mesero, alimentos, LocalDate.now(), LocalTime.now(), total, true);
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido modificarPedido(Long pedidoId, List<Long> nuevosAlimentoIds) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + pedidoId));
        List<Alimento> nuevosAlimentos = alimentoRepository.findAllById(nuevosAlimentoIds);
        pedido.setAlimentosAdquiridos(nuevosAlimentos);
        pedido.setPrecioTotalPedido(nuevosAlimentos.stream().mapToDouble(Alimento::getPrecio).sum());
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido cancelarPedido(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + pedidoId));
        pedido.setEstado(false);
        return pedidoRepository.save(pedido);
    }

    @Override
    public Pedido entregarPedido(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado con id: " + pedidoId));
        pedido.setEstado(false);
        return pedidoRepository.save(pedido);
    }

    @Override
    public List<Mesero> buscarPorNombre(String nombre) {
        return meseroRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
