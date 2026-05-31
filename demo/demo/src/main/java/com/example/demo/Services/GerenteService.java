package com.example.demo.Services;

import com.example.demo.entities.*;

import java.util.List;

public interface GerenteService extends BaseService<Gerente, Long> {

    Empleado agregarEmpleado(Empleado empleado);

    void borrarEmpleado(Long empleadoId);

    Empleado modificarEmpleado(Empleado empleado);

    Mesero agregarMesero(Mesero mesero);

    Chef agregarChef(Chef chef);

    List<Pedido> visualizarPedidos();

    Ingrediente agregarItemDespensa(Long despensaId, Ingrediente ingrediente);

    void eliminarItemDespensa(Long despensaId, Long ingredienteId);

    String generarPagoEmpleado(Long empleadoId);
}
