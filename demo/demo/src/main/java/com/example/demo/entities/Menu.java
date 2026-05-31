package com.example.demo.entities;


import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "menu")
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "gerente_id", nullable = false)
    private Gerente miGerente;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    @JoinColumn(name = "menu_id")
    private List<Alimento> alimentos;


    public Menu() {}

    public Menu(Gerente miGerente, List<Alimento> alimentos) {
        this.miGerente = miGerente;
        this.alimentos = alimentos;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Gerente getMiGerente() { return miGerente; }
    public void setMiGerente(Gerente miGerente) { this.miGerente = miGerente; }

    public List<Alimento> getAlimentos() { return alimentos; }
    public void setAlimentos(List<Alimento> alimentos) { this.alimentos = alimentos; }
}
