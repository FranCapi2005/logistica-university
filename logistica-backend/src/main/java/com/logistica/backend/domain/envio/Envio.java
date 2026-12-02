package com.logistica.backend.domain;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "envios", uniqueConstraints = @UniqueConstraint(columnNames = "codigoSeguimiento"))
public class Envio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 12)
    private String codigoSeguimiento;

    @Column(nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(nullable = false, precision = 10, scale = 2)
    private Double pesoTotal;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "transportista_id", nullable = false)
    private Transportista transportista;

    @OneToMany(mappedBy = "envio", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<RutaEnvio> rutas;

    @OneToMany(mappedBy = "envio", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private List<IncidenciaEnvio> incidencias;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "envio_aduana",
        joinColumns = @JoinColumn(name = "envio_id"),
        inverseJoinColumns = @JoinColumn(name = "aduana_id")
    )
    private List<AduanaInvolucrada> aduanas;

    public Envio() {}

    public Envio(String codigoSeguimiento, LocalDateTime fechaCreacion, Double pesoTotal, Transportista transportista) {
        this.codigoSeguimiento = codigoSeguimiento;
        this.fechaCreacion = fechaCreacion;
        this.pesoTotal = pesoTotal;
        this.transportista = transportista;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoSeguimiento() { return codigoSeguimiento; }
    public void setCodigoSeguimiento(String codigoSeguimiento) { this.codigoSeguimiento = codigoSeguimiento; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public Double getPesoTotal() { return pesoTotal; }
    public void setPesoTotal(Double pesoTotal) { this.pesoTotal = pesoTotal; }
    public Transportista getTransportista() { return transportista; }
    public void setTransportista(Transportista transportista) { this.transportista = transportista; }
    public List<RutaEnvio> getRutas() { return rutas; }
    public void setRutas(List<RutaEnvio> rutas) { this.rutas = rutas; }
    public List<IncidenciaEnvio> getIncidencias() { return incidencias; }
    public void setIncidencias(List<IncidenciaEnvio> incidencias) { this.incidencias = incidencias; }
    public List<AduanaInvolucrada> getAduanas() { return aduanas; }
    public void setAduanas(List<AduanaInvolucrada> aduanas) { this.aduanas = aduanas; }
}