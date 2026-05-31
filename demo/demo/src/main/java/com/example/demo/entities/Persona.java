package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "persona")
public abstract class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String cedula;

    @Column
    private String telefono;

    @Column
    private String correo;

    @Column(unique = true)
    private String usuario = null;

    @Column
    private String contrasena = null;


    public Persona() {}

    public Persona(String nombre, String cedula, String telefono,
                   String correo, String usuario, String contrasena) {
        this.nombre     = nombre;
        this.cedula     = cedula;
        this.telefono   = telefono;
        this.correo     = correo;
        this.usuario    = usuario;
        this.contrasena = contrasena;
    }


    public void restablecerContrasena() {
        this.contrasena = null;
    }

    public void iniciarSesion(String[] credenciales) {
        // lógica de autenticación
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}
