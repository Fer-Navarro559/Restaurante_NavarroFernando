package com.example.demo.entities;


import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Table(name = "pedido")
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "cliente_id", nullable = false)
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "mesero_id", nullable = false)
    private Mesero mesero;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "pedido_alimento",
            joinColumns = @JoinColumn(name = "pedido_id"),
            inverseJoinColumns = @JoinColumn(name = "alimento_id")
    )
    private List<Alimento> alimentosAdquiridos;

    @Column(nullable = false)
    private LocalDate fechaPedido;

    @Column(nullable = false)
    private LocalTime horaPedido;

    @Column(nullable = false)
    private double precioTotalPedido;

    @Column(nullable = false)
    private boolean estado;


    public Pedido() {}

    public Pedido(Cliente cliente, Mesero mesero,
                  List<Alimento> alimentosAdquiridos,
                  LocalDate fechaPedido, LocalTime horaPedido,
                  double precioTotalPedido, boolean estado) {
        this.cliente             = cliente;
        this.mesero              = mesero;
        this.alimentosAdquiridos = alimentosAdquiridos;
        this.fechaPedido         = fechaPedido;
        this.horaPedido          = horaPedido;
        this.precioTotalPedido   = precioTotalPedido;
        this.estado              = estado;
    }

    // ── Getters & Setters ──────────────────────────────────────

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Mesero getMesero() { return mesero; }
    public void setMesero(Mesero mesero) { this.mesero = mesero; }

    public List<Alimento> getAlimentosAdquiridos() { return alimentosAdquiridos; }
    public void setAlimentosAdquiridos(List<Alimento> alimentosAdquiridos) {
        this.alimentosAdquiridos = alimentosAdquiridos;
    }

    public LocalDate getFechaPedido() { return fechaPedido; }
    public void setFechaPedido(LocalDate fechaPedido) { this.fechaPedido = fechaPedido; }

    public LocalTime getHoraPedido() { return horaPedido; }
    public void setHoraPedido(LocalTime horaPedido) { this.horaPedido = horaPedido; }

    public double getPrecioTotalPedido() { return precioTotalPedido; }
    public void setPrecioTotalPedido(double precioTotalPedido) {
        this.precioTotalPedido = precioTotalPedido;
    }

    public boolean isEstado() { return estado; }
    public void setEstado(boolean estado) { this.estado = estado; }
}


