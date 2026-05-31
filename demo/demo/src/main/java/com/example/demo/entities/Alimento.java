package com.example.demo.entities;


import jakarta.persistence.*;


@Entity
@Table(name = "alimento")
public class Alimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private double precio;

    @Enumerated(EnumType.STRING)
    @Column
    private PlatoFuerte platoFuerte;

    @Enumerated(EnumType.STRING)
    @Column
    private Bebida bebida;

    @Enumerated(EnumType.STRING)
    @Column
    private Postres postre;

    @Enumerated(EnumType.STRING)
    @Column
    private Adicionales adicional;

    @ManyToOne
    @JoinColumn(name = "receta_id")
    private Receta receta;   // null si no tiene receta asociada


    public Alimento() {}

    public Alimento(String nombre, double precio, Receta receta) {
        this.nombre = nombre;
        this.precio = precio;
        this.receta = receta;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public PlatoFuerte getPlatoFuerte() { return platoFuerte; }
    public void setPlatoFuerte(PlatoFuerte platoFuerte) { this.platoFuerte = platoFuerte; }

    public Bebida getBebida() { return bebida; }
    public void setBebida(Bebida bebida) { this.bebida = bebida; }

    public Postres getPostre() { return postre; }
    public void setPostre(Postres postre) { this.postre = postre; }

    public Adicionales getAdicional() { return adicional; }
    public void setAdicional(Adicionales adicional) { this.adicional = adicional; }

    public Receta getReceta() { return receta; }
    public void setReceta(Receta receta) { this.receta = receta; }
}

