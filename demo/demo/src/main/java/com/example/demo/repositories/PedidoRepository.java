package com.example.demo.repositories;


import com.example.demo.entities.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {

    List<Pedido> findByEstado(boolean estado);

    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByMeseroId(Long meseroId);

    List<Pedido> findByFechaPedido(LocalDate fechaPedido);

    List<Pedido> findByFechaPedidoBetween(LocalDate desde, LocalDate hasta);
}
