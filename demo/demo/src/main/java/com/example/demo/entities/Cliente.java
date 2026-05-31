package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "cliente")
public class Cliente extends Persona {

    @ManyToOne
    @JoinColumn(name = "mesero_id")
    private Mesero miMesero;


    public Cliente() {}

    public Cliente(String nombre, String cedula, String telefono,
                   String correo, String usuario, String contrasena,
                   Mesero miMesero) {
        super(nombre, cedula, telefono, correo, usuario, contrasena);
        this.miMesero = miMesero;
    }


    public void registrarse(String[] datosCliente) {
        // lógica delegada al service
    }

    public void reservarMesa() {
        // lógica delegada al service
    }

    public void cancelarReservacion() {
        // lógica delegada al service
    }

    public Mesero getMiMesero() { return miMesero; }
    public void setMiMesero(Mesero miMesero) { this.miMesero = miMesero; }
}
