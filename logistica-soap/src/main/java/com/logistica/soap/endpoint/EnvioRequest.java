package com.logistica.soap.endpoint;

/**
 * Request SOAP para registro de envío.
 */
public class EnvioRequest {

    private String codigoSeguimiento;
    private Double pesoTotal;
    private String transportistaCuit;

    public EnvioRequest() {}

    public EnvioRequest(String codigoSeguimiento, Double pesoTotal, String transportistaCuit) {
        this.codigoSeguimiento = codigoSeguimiento;
        this.pesoTotal = pesoTotal;
        this.transportistaCuit = transportistaCuit;
    }

    public String getCodigoSeguimiento() { return codigoSeguimiento; }
    public void setCodigoSeguimiento(String codigoSeguimiento) { this.codigoSeguimiento = codigoSeguimiento; }
    public Double getPesoTotal() { return pesoTotal; }
    public void setPesoTotal(Double pesoTotal) { this.pesoTotal = pesoTotal; }
    public String getTransportistaCuit() { return transportistaCuit; }
    public void setTransportistaCuit(String transportistaCuit) { this.transportistaCuit = transportistaCuit; }
}
