package com.logistica.rest.dto;

import java.time.LocalDateTime;

/**
 * DTO de {@link com.logistica.backend.domain.IncidenciaEnvio}.
 */
public class IncidenciaEnvioDTO {

    private Long id;
    private Long envioId;
    private String descripcion;
    private LocalDateTime fechaRegistro;
    private Boolean bloqueante;
    private Boolean resuelta;

    public IncidenciaEnvioDTO() {}

    public IncidenciaEnvioDTO(Long id, Long envioId, String descripcion,
                              LocalDateTime fechaRegistro, Boolean bloqueante, Boolean resuelta) {
        this.id = id;
        this.envioId = envioId;
        this.descripcion = descripcion;
        this.fechaRegistro = fechaRegistro;
        this.bloqueante = bloqueante;
        this.resuelta = resuelta;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getEnvioId() { return envioId; }
    public void setEnvioId(Long envioId) { this.envioId = envioId; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public Boolean getBloqueante() { return bloqueante; }
    public void setBloqueante(Boolean bloqueante) { this.bloqueante = bloqueante; }
    public Boolean getResuelta() { return resuelta; }
    public void setResuelta(Boolean resuelta) { this.resuelta = resuelta; }
}
