package com.example.demo.entities;


import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "despensa")
public class Despensa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "gerente_id", nullable = false)
    private Gerente gerente;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "despensa_id")
    private List<Ingrediente> misIngredientes;


    public Despensa() {}

    public Despensa(Gerente gerente, List<Ingrediente> misIngredientes) {
        this.gerente          = gerente;
        this.misIngredientes  = misIngredientes;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Gerente getGerente() { return gerente; }
    public void setGerente(Gerente gerente) { this.gerente = gerente; }

    public List<Ingrediente> getMisIngredientes() { return misIngredientes; }
    public void setMisIngredientes(List<Ingrediente> misIngredientes) { this.misIngredientes = misIngredientes; }
}


