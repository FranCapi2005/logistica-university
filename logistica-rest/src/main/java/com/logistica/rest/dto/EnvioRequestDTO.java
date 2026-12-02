package com.logistica.rest.dto;

/**
 * DTO de request para registrar un envío (R1).
 */
public class EnvioRequestDTO {

    private String codigoSeguimiento;
    private Double pesoTotal;
    private String transportistaCuit;
    private String transportistaTipo;

    public EnvioRequestDTO() {}

    public EnvioRequestDTO(String codigoSeguimiento, Double pesoTotal,
                           String transportistaCuit, String transportistaTipo) {
        this.codigoSeguimiento = codigoSeguimiento;
        this.pesoTotal = pesoTotal;
        this.transportistaCuit = transportistaCuit;
        this.transportistaTipo = transportistaTipo;
    }

    public String getCodigoSeguimiento() { return codigoSeguimiento; }
    public void setCodigoSeguimiento(String codigoSeguimiento) { this.codigoSeguimiento = codigoSeguimiento; }
    public Double getPesoTotal() { return pesoTotal; }
    public void setPesoTotal(Double pesoTotal) { this.pesoTotal = pesoTotal; }
    public String getTransportistaCuit() { return transportistaCuit; }
    public void setTransportistaCuit(String transportistaCuit) { this.transportistaCuit = transportistaCuit; }
    public String getTransportistaTipo() { return transportistaTipo; }
    public void setTransportistaTipo(String transportistaTipo) { this.transportistaTipo = transportistaTipo; }
}
