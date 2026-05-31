package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "mesero")
public class Mesero extends Empleado {

    @Column(nullable = false)
    private double salario;


    public Mesero() {}

    public Mesero(String nombre, String cedula, String telefono,
                  String correo, String usuario, String contrasena,
                  java.time.LocalDate fechaVinculacion,
                  java.time.LocalTime horaIngreso,
                  java.time.LocalTime horaSalida,
                  double salario) {
        super(nombre, cedula, telefono, correo, usuario, contrasena,
                fechaVinculacion, horaIngreso, horaSalida);
        this.salario = salario;
    }


    public void tomarPedido(String[] datosPedido) {
        // lógica delegada al service
    }

    public void cancelarPedido(String[] datosPedido) {
        // lógica delegada al service
    }

    public void modificarPedido(String[] datosPedido) {
        // lógica delegada al service
    }

    public void entregarPedido(String[] datosPedido) {
        // lógica delegada al service
    }


    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}
