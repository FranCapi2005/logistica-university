package com.logistica.rest.dto;

import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO de {@link com.logistica.backend.domain.Envio} para interfaces públicas.
 * Las entidades JPA nunca se exponen directamente en capas de transporte.
 */
public class EnvioDTO {

    private Long id;
    private String codigoSeguimiento;
    private LocalDateTime fechaCreacion;
    private Double pesoTotal;
    private TransportistaDTO transportista;
    private List<RutaEnvioDTO> rutas;
    private List<IncidenciaEnvioDTO> incidencias;
    private List<AduanaInvolucradaDTO> aduanas;

    public EnvioDTO() {}

    public EnvioDTO(Long id, String codigoSeguimiento, LocalDateTime fechaCreacion,
                    Double pesoTotal, TransportistaDTO transportista) {
        this.id = id;
        this.codigoSeguimiento = codigoSeguimiento;
        this.fechaCreacion = fechaCreacion;
        this.pesoTotal = pesoTotal;
        this.transportista = transportista;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoSeguimiento() { return codigoSeguimiento; }
    public void setCodigoSeguimiento(String codigoSeguimiento) { this.codigoSeguimiento = codigoSeguimiento; }
    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }
    public Double getPesoTotal() { return pesoTotal; }
    public void setPesoTotal(Double pesoTotal) { this.pesoTotal = pesoTotal; }
    public TransportistaDTO getTransportista() { return transportista; }
    public void setTransportista(TransportistaDTO transportista) { this.transportista = transportista; }
    public List<RutaEnvioDTO> getRutas() { return rutas; }
    public void setRutas(List<RutaEnvioDTO> rutas) { this.rutas = rutas; }
    public List<IncidenciaEnvioDTO> getIncidencias() { return incidencias; }
    public void setIncidencias(List<IncidenciaEnvioDTO> incidencias) { this.incidencias = incidencias; }
    public List<AduanaInvolucradaDTO> getAduanas() { return aduanas; }
    public void setAduanas(List<AduanaInvolucradaDTO> aduanas) { this.aduanas = aduanas; }
}
