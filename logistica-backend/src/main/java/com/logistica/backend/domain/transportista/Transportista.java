package com.logistica.backend.domain;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "transportistas")
public class Transportista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 11)
    private String cuit;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoTransporte tipoTransporte;

    @OneToMany(mappedBy = "transportista", fetch = FetchType.LAZY)
    private List<Envio> envios;

    public Transportista() {}

    public Transportista(String cuit, TipoTransporte tipoTransporte) {
        this.cuit = cuit;
        this.tipoTransporte = tipoTransporte;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCuit() { return cuit; }
    public void setCuit(String cuit) { this.cuit = cuit; }
    public TipoTransporte getTipoTransporte() { return tipoTransporte; }
    public void setTipoTransporte(TipoTransporte tipoTransporte) { this.tipoTransporte = tipoTransporte; }
    public List<Envio> getEnvios() { return envios; }
    public void setEnvios(List<Envio> envios) { this.envios = envios; }
}