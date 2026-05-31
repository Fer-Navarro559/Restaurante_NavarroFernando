package com.example.demo.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "ingrediente")
public class Ingrediente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private int cantidadStock;

    @Column(nullable = false)
    private String descripcion;

    public Ingrediente() {}

    public Ingrediente(int cantidadStock, String descripcion) {
        this.cantidadStock = cantidadStock;
        this.descripcion   = descripcion;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getCantidadStock() { return cantidadStock; }
    public void setCantidadStock(int cantidadStock) { this.cantidadStock = cantidadStock; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}

