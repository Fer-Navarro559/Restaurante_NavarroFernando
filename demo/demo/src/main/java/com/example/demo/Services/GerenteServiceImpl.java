package com.example.demo.Services;


import com.example.demo.entities.*;
import com.example.demo.repositories.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class GerenteServiceImpl implements GerenteService {

    private final GerenteRepository gerenteRepository;
    private final EmpleadoRepository empleadoRepository;
    private final DespensaRepository despensaRepository;
    private final IngredienteRepository ingredienteRepository;
    private final PedidoRepository pedidoRepository;
    private final MeseroRepository meseroRepository;
    private final ChefRepository chefRepository;

    public GerenteServiceImpl(GerenteRepository gerenteRepository,
                              EmpleadoRepository empleadoRepository,
                              DespensaRepository despensaRepository,
                              IngredienteRepository ingredienteRepository,
                              PedidoRepository pedidoRepository,
                              MeseroRepository meseroRepository,
                              ChefRepository chefRepository) {
        this.gerenteRepository     = gerenteRepository;
        this.empleadoRepository    = empleadoRepository;
        this.despensaRepository    = despensaRepository;
        this.ingredienteRepository = ingredienteRepository;
        this.pedidoRepository      = pedidoRepository;
        this.meseroRepository      = meseroRepository;
        this.chefRepository        = chefRepository;
    }

    @Override
    public Gerente guardar(Gerente gerente) {
        return gerenteRepository.save(gerente);
    }

    @Override
    public Gerente buscarPorId(Long id) {
        return gerenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gerente no encontrado con id: " + id));
    }

    @Override
    public List<Gerente> listarTodos() {
        return gerenteRepository.findAll();
    }

    @Override
    public void eliminar(Long id) {
        gerenteRepository.deleteById(id);
    }

    @Override
    public Empleado agregarEmpleado(Empleado empleado) {
        return empleadoRepository.save(empleado);
    }

    @Override
    public void borrarEmpleado(Long empleadoId) {
        empleadoRepository.deleteById(empleadoId);
    }

    @Override
    public Empleado modificarEmpleado(Empleado empleado) {
        if (!empleadoRepository.existsById(empleado.getId())) {
            throw new RuntimeException("Empleado no encontrado con id: " + empleado.getId());
        }
        return empleadoRepository.save(empleado);
    }

    @Override
    public Mesero agregarMesero(Mesero mesero) {
        return meseroRepository.save(mesero);
    }

    @Override
    public Chef agregarChef(Chef chef) {
        return chefRepository.save(chef);
    }

    @Override
    public List<Pedido> visualizarPedidos() {
        return pedidoRepository.findAll();
    }

    @Override
    public Ingrediente agregarItemDespensa(Long despensaId, Ingrediente ingrediente) {
        Despensa despensa = despensaRepository.findById(despensaId)
                .orElseThrow(() -> new RuntimeException("Despensa no encontrada con id: " + despensaId));
        Ingrediente guardado = ingredienteRepository.save(ingrediente);
        despensa.getMisIngredientes().add(guardado);
        despensaRepository.save(despensa);
        return guardado;
    }

    @Override
    public void eliminarItemDespensa(Long despensaId, Long ingredienteId) {
        Despensa despensa = despensaRepository.findById(despensaId)
                .orElseThrow(() -> new RuntimeException("Despensa no encontrada con id: " + despensaId));
        despensa.getMisIngredientes().removeIf(i -> i.getId().equals(ingredienteId));
        despensaRepository.save(despensa);
    }

    @Override
    public String generarPagoEmpleado(Long empleadoId) {
        Empleado empleado = empleadoRepository.findById(empleadoId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + empleadoId));
        double salario = 0.0;
        if (empleado instanceof Mesero) {
            salario = ((Mesero) empleado).getSalario();
        } else if (empleado instanceof Chef) {
            salario = ((Chef) empleado).getSalario();
        }
        return "Pago generado para " + empleado.getNombre() + ": $" + salario;
    }
}

