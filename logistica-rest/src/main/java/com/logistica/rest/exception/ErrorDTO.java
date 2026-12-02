package com.logistica.rest.exception;

/**
 * Cuerpo de respuesta de error para HTTP 409.
 */
public class ErrorDTO {

    private int status;
    private String codigo;
    private String mensaje;

    public ErrorDTO() {}

    public ErrorDTO(int status, String codigo, String mensaje) {
        this.status = status;
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    public String getMensaje() { return mensaje; }
    public void setMensaje(String mensaje) { this.mensaje = mensaje; }
}
