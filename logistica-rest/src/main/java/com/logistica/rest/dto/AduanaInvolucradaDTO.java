package com.logistica.rest.dto;

/**
 * DTO de {@link com.logistica.backend.domain.AduanaInvolucrada}.
 */
public class AduanaInvolucradaDTO {

    private Long id;
    private String codigoAduana;
    private String pais;

    public AduanaInvolucradaDTO() {}

    public AduanaInvolucradaDTO(Long id, String codigoAduana, String pais) {
        this.id = id;
        this.codigoAduana = codigoAduana;
        this.pais = pais;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoAduana() { return codigoAduana; }
    public void setCodigoAduana(String codigoAduana) { this.codigoAduana = codigoAduana; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
}
