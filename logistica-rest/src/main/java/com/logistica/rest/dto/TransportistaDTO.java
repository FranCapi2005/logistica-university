package com.logistica.rest.dto;

import com.logistica.backend.domain.TipoTransporte;

/**
 * DTO de {@link com.logistica.backend.domain.Transportista}.
 */
public class TransportistaDTO {

    private Long id;
    private String cuit;
    private TipoTransporte tipoTransporte;

    public TransportistaDTO() {}

    public TransportistaDTO(Long id, String cuit, TipoTransporte tipoTransporte) {
        this.id = id;
        this.cuit = cuit;
        this.tipoTransporte = tipoTransporte;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCuit() { return cuit; }
    public void setCuit(String cuit) { this.cuit = cuit; }
    public TipoTransporte getTipoTransporte() { return tipoTransporte; }
    public void setTipoTransporte(TipoTransporte tipoTransporte) { this.tipoTransporte = tipoTransporte; }
}
