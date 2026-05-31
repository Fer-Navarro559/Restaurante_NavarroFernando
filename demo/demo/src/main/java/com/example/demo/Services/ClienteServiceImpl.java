package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClienteServiceImpl implements ClienteService {

    private final ClienteRepository clienteRepository;
    private final MeseroRepository meseroRepository;

    public ClienteServiceImpl(ClienteRepository clienteRepository,
                              MeseroRepository meseroRepository) {
        this.clienteRepository = clienteRepository;
        this.meseroRepository  = meseroRepository;
    }

    @Override
    public Cliente guardar(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @Override
    public Cliente buscarPorId(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con id: " + id));
    }

    @Override
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        clienteRepository.deleteById(id);
    }

    @Override
    public Cliente asignarMesero(Long clienteId, Long meseroId) {
        Cliente cliente = buscarPorId(clienteId);
        Mesero mesero = meseroRepository.findById(meseroId)
                .orElseThrow(() -> new RuntimeException("Mesero no encontrado con id: " + meseroId));
        cliente.setMiMesero(mesero);
        return clienteRepository.save(cliente);
    }

    @Override
    public String reservarMesa(Long clienteId) {
        Cliente cliente = buscarPorId(clienteId);
        return "Mesa reservada para el cliente: " + cliente.getNombre();
    }

    @Override
    public String cancelarReservacion(Long clienteId) {
        Cliente cliente = buscarPorId(clienteId);
        return "Reservación cancelada para el cliente: " + cliente.getNombre();
    }

    @Override
    public List<Cliente> buscarPorNombre(String nombre) {
        return clienteRepository.findByNombreContainingIgnoreCase(nombre);
    }
}
