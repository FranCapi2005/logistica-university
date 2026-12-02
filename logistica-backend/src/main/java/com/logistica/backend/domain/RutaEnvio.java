package com.logistica.backend.domain;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "rutas_envio", uniqueConstraints = @UniqueConstraint(columnNames = {"envio_id", "orden"}))
public class RutaEnvio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "envio_id", nullable = false)
    private Envio envio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_origen_id", nullable = false)
    private Sucursal sucursalOrigen;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sucursal_destino_id", nullable = false)
    private Sucursal sucursalDestino;

    @Column(nullable = false)
    private Integer orden;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoRuta estado;

    @Version
    @Column(nullable = false)
    private Long version;

    @OneToMany(mappedBy = "ruta", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<HistorialEstadoRuta> historial;

    public RutaEnvio() {}

    public RutaEnvio(Envio envio, Sucursal sucursalOrigen, Sucursal sucursalDestino, Integer orden, EstadoRuta estado) {
        this.envio = envio;
        this.sucursalOrigen = sucursalOrigen;
        this.sucursalDestino = sucursalDestino;
        this.orden = orden;
        this.estado = estado;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Envio getEnvio() { return envio; }
    public void setEnvio(Envio envio) { this.envio = envio; }
    public Sucursal getSucursalOrigen() { return sucursalOrigen; }
    public void setSucursalOrigen(Sucursal sucursalOrigen) { this.sucursalOrigen = sucursalOrigen; }
    public Sucursal getSucursalDestino() { return sucursalDestino; }
    public void setSucursalDestino(Sucursal sucursalDestino) { this.sucursalDestino = sucursalDestino; }
    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }
    public EstadoRuta getEstado() { return estado; }
    public void setEstado(EstadoRuta estado) { this.estado = estado; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
    public List<HistorialEstadoRuta> getHistorial() { return historial; }
    public void setHistorial(List<HistorialEstadoRuta> historial) { this.historial = historial; }
}