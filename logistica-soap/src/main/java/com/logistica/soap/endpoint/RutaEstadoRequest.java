package com.logistica.soap.endpoint;

/**
 * Request SOAP para actualizar estado de ruta.
 */
public class RutaEstadoRequest {

    private Long rutaId;
    private String estado;
    private Long version;

    public RutaEstadoRequest() {}

    public RutaEstadoRequest(Long rutaId, String estado, Long version) {
        this.rutaId = rutaId;
        this.estado = estado;
        this.version = version;
    }

    public Long getRutaId() { return rutaId; }
    public void setRutaId(Long rutaId) { this.rutaId = rutaId; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
}
