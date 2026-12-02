package com.logistica.backend.domain;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "aduana_involucrada", uniqueConstraints = @UniqueConstraint(columnNames = "codigoAduana"))
public class AduanaInvolucrada {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 6)
    private String codigoAduana;

    @Column(nullable = false)
    private String pais;

    @ManyToMany(mappedBy = "aduanas", fetch = FetchType.LAZY)
    private List<Envio> envios;

    public AduanaInvolucrada() {}

    public AduanaInvolucrada(String codigoAduana, String pais) {
        this.codigoAduana = codigoAduana;
        this.pais = pais;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCodigoAduana() { return codigoAduana; }
    public void setCodigoAduana(String codigoAduana) { this.codigoAduana = codigoAduana; }
    public String getPais() { return pais; }
    public void setPais(String pais) { this.pais = pais; }
    public List<Envio> getEnvios() { return envios; }
    public void setEnvios(List<Envio> envios) { this.envios = envios; }
}