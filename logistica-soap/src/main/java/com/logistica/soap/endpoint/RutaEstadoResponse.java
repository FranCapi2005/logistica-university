package com.logistica.soap.endpoint;

/**
 * Response SOAP para actualización de estado de ruta.
 */
public class RutaEstadoResponse {

    private Long id;
    private String estado;
    private Long version;
    private String mensaje;

    public RutaEstadoResponse() {}

    public RutaEstadoResponse(Long id, String estado, Long version, String mensaje) {
        this.id = id;
        this.estado = estado;
        this.version = version;
        this.mensaje = mensaje;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
