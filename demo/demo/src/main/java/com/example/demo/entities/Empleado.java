package com.example.demo.entities;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "empleado")
public class Empleado extends Persona {

    @Column(nullable = false)
    private LocalDate fechaVinculacion;

    @Column(nullable = false)
    private LocalTime horaIngreso;

    @Column(nullable = false)
    private LocalTime horaSalida;


    public Empleado() {}

    public Empleado(String nombre, String cedula, String telefono,
                    String correo, String usuario, String contrasena,
                    LocalDate fechaVinculacion, LocalTime horaIngreso,
                    LocalTime horaSalida) {
        super(nombre, cedula, telefono, correo, usuario, contrasena);
        this.fechaVinculacion = fechaVinculacion;
        this.horaIngreso      = horaIngreso;
        this.horaSalida       = horaSalida;
    }


    public void registrarEntrada(LocalTime hora) {
        this.horaIngreso = hora;
    }

    public void registrarSalida(LocalTime hora) {
        this.horaSalida = hora;
    }


    public LocalDate getFechaVinculacion() { return fechaVinculacion; }
    public void setFechaVinculacion(LocalDate fechaVinculacion) {
        this.fechaVinculacion = fechaVinculacion;
    }

    public LocalTime getHoraIngreso() { return horaIngreso; }
    public void setHoraIngreso(LocalTime horaIngreso) {
        this.horaIngreso = horaIngreso;
    }

    public LocalTime getHoraSalida() { return horaSalida; }
    public void setHoraSalida(LocalTime horaSalida) {
        this.horaSalida = horaSalida;
    }
}
