package com.logistica.backend.domain;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "historial_estado_ruta")
public class HistorialEstadoRuta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ruta_id", nullable = false)
    private RutaEnvio ruta;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoRuta estadoAnterior;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoRuta estadoNuevo;

    @Column(nullable = false)
    private LocalDateTime fechaCambio;

    public HistorialEstadoRuta() {}

    public HistorialEstadoRuta(RutaEnvio ruta, EstadoRuta estadoAnterior, EstadoRuta estadoNuevo, LocalDateTime fechaCambio) {
        this.ruta = ruta;
        this.estadoAnterior = estadoAnterior;
        this.estadoNuevo = estadoNuevo;
        this.fechaCambio = fechaCambio;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public RutaEnvio getRuta() { return ruta; }
    public void setRuta(RutaEnvio ruta) { this.ruta = ruta; }
    public EstadoRuta getEstadoAnterior() { return estadoAnterior; }
    public void setEstadoAnterior(EstadoRuta estadoAnterior) { this.estadoAnterior = estadoAnterior; }
    public EstadoRuta getEstadoNuevo() { return estadoNuevo; }
    public void setEstadoNuevo(EstadoRuta estadoNuevo) { this.estadoNuevo = estadoNuevo; }
    public LocalDateTime getFechaCambio() { return fechaCambio; }
    public void setFechaCambio(LocalDateTime fechaCambio) { this.fechaCambio = fechaCambio; }
}