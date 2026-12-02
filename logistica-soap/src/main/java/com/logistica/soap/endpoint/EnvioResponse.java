package com.logistica.soap.endpoint;

/**
 * Response SOAP para envío.
 */
public class EnvioResponse {

    private Long id;
    private String codigoSeguimiento;
    private String estado;
    private String mensaje;

    public EnvioResponse() {}

    public EnvioResponse(Long id, String codigoSeguimiento, String estado, String mensaje) {
        this.id = id;
        this.codigoSeguimiento = codigoSeguimiento;
        this.estado = estado;
        this.mensaje = mensaje;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoSeguimiento() { return codigoSeguimiento; }
    public void setCodigoSeguimiento(String codigoSeguimiento) { this.codigoSeguimiento = codigoSeguimiento; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
