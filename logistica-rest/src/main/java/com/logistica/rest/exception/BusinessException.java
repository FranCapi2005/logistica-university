package com.logistica.rest.exception;

/**
 * Excepción de negocio que se traduce a HTTP 409 Conflict. Se usa para
 * hacer cumplir las reglas de negocio RN1-RN4.
 */
public class BusinessException extends RuntimeException {

    private final String codigo;
    private final String mensaje;

    public BusinessException(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
        this.mensaje = mensaje;
    }

    public String getCodigo() { return codigo; }
    public String getMensaje() { return mensaje; }
}
