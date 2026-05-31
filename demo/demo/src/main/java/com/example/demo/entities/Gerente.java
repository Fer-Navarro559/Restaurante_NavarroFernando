package com.example.demo.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "gerente")
public class Gerente extends Persona {


    public Gerente() {}

    public Gerente(String nombre, String cedula, String telefono,
                   String correo, String usuario, String contrasena) {
        super(nombre, cedula, telefono, correo, usuario, contrasena);
    }


    public void agregarEmpleado(String[] datosEmpleado) {
        // lógica delegada al service
    }

    public void borrarEmpleado(String[] datosEmpleado) {
        // lógica delegada al service
    }

    public void modificarEmpleado(String[] datosEmpleado) {
        // lógica delegada al service
    }

    public void visualizarVentas() {
        // lógica delegada al service
    }

    public void visualizarPedidos() {
        // lógica delegada al service
    }

    public void generarPagoEmpleado(String nombreEmpleado) {
        // lógica delegada al service
    }

    public void agregarItemDespensa(String[] items) {
        // lógica delegada al service
    }

    public void eliminarItemDespensa(String[] items) {
        // lógica delegada al service
    }
}
