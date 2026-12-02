package com.logistica.backend.domain;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidencias_envio")
public class IncidenciaEnvio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "envio_id", nullable = false)
    private Envio envio;

    @Column(nullable = false, length = 255)
    private String descripcion;

    @Column(nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(nullable = false)
    private Boolean bloqueante;

    @Column(nullable = false)
    private Boolean resuelta = false;

    public IncidenciaEnvio() {}

    public IncidenciaEnvio(Envio envio, String descripcion, LocalDateTime fechaRegistro, Boolean bloqueante, Boolean resuelta) {
        this.envio = envio;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.bloqueante = bloqueante;
        this.resuelta = resuelta;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Envio getEnvio() { return envio; }
    public void setEnvio(Envio envio) { this.envio = envio; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public Boolean getBloqueante() { return bloqueante; }
    public void setBloqueante(Boolean bloqueante) { this.bloqueante = bloqueante; }
    public Boolean getResuelta() { return resuelta; }
    public void setResuelta(Boolean resuelta) { this.resuelta = resuelta; }
}