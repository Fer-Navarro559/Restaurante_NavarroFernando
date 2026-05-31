package com.example.demo.entities;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "receta")
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "chef_id", nullable = false)
    private Chef nombreChef;

    @Column(nullable = false)
    private String nombreReceta;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "receta_ingrediente",
            joinColumns = @JoinColumn(name = "receta_id"),
            inverseJoinColumns = @JoinColumn(name = "ingrediente_id")
    )
    private List<Ingrediente> ingredientes;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String descripcionProceso;


    public Receta() {}

    public Receta(Chef nombreChef, String nombreReceta,
                  List<Ingrediente> ingredientes, String descripcionProceso) {
        this.nombreChef        = nombreChef;
        this.nombreReceta      = nombreReceta;
        this.ingredientes      = ingredientes;
        this.descripcionProceso = descripcionProceso;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Chef getNombreChef() { return nombreChef; }
    public void setNombreChef(Chef nombreChef) { this.nombreChef = nombreChef; }

    public String getNombreReceta() { return nombreReceta; }
    public void setNombreReceta(String nombreReceta) { this.nombreReceta = nombreReceta; }

    public List<Ingrediente> getIngredientes() { return ingredientes; }
    public void setIngredientes(List<Ingrediente> ingredientes) { this.ingredientes = ingredientes; }

    public String getDescripcionProceso() { return descripcionProceso; }
    public void setDescripcionProceso(String descripcionProceso) { this.descripcionProceso = descripcionProceso; }
}


