package com.logistica.rest.dto;

import com.logistica.backend.domain.EstadoRuta;

/**
 * DTO de {@link com.logistica.backend.domain.RutaEnvio}.
 */
public class RutaEnvioDTO {

    private Long id;
    private Long envioId;
    private Long sucursalOrigenId;
    private Long sucursalDestinoId;
    private Integer orden;
    private EstadoRuta estado;
    private Long version;

    public RutaEnvioDTO() {}

    public RutaEnvioDTO(Long id, Long envioId, Long sucursalOrigenId,
                        Long sucursalDestinoId, Integer orden, EstadoRuta estado, Long version) {
        this.id = id;
        this.envioId = envioId;
        this.sucursalOrigenId = sucursalOrigenId;
        this.sucursalDestinoId = sucursalDestinoId;
        this.orden = orden;
        this.estado = estado;
        this.version = version;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getEnvioId() { return envioId; }
    public void setEnvioId(Long envioId) { this.envioId = envioId; }
    public Long getSucursalOrigenId() { return sucursalOrigenId; }
    public void setSucursalOrigenId(Long sucursalOrigenId) { this.sucursalOrigenId = sucursalOrigenId; }
    public Long getSucursalDestinoId() { return sucursalDestinoId; }
    public void setSucursalDestinoId(Long sucursalDestinoId) { this.sucursalDestinoId = sucursalDestinoId; }
    public Integer getOrden() { return orden; }
    public void setOrden(Integer orden) { this.orden = orden; }
    public EstadoRuta getEstado() { return estado; }
    public void setEstado(EstadoRuta estado) { this.estado = estado; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
