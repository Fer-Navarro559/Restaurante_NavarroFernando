package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "chef")
public class Chef extends Empleado {

    @Column(nullable = false)
    private double salario;

    public Chef() {}

    public Chef(String nombre, String cedula, String telefono,
                String correo, String usuario, String contrasena,
                java.time.LocalDate fechaVinculacion,
                java.time.LocalTime horaIngreso,
                java.time.LocalTime horaSalida,
                double salario) {
        super(nombre, cedula, telefono, correo, usuario, contrasena,
                fechaVinculacion, horaIngreso, horaSalida);
        this.salario = salario;
    }

    public double getSalario() { return salario; }
    public void setSalario(double salario) { this.salario = salario; }
}