package com.logistica.rest.dto;

/**
 * DTO de request para actualizar el estado de una ruta (R3).
 */
public class RutaEstadoDTO {

    private Long version;
    private String estado;

    public RutaEstadoDTO() {}

    public RutaEstadoDTO(Long version, String estado) {
        this.version = version;
        this.estado = estado;
    }

    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
