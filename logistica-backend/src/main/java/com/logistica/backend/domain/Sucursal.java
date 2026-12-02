package com.logistica.backend.domain;

import javax.persistence.*;
import java.util.List;

@Entity
@Table(name = "sucursales")
public class Sucursal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false)
    private String ciudad;

    @Column(nullable = false, length = 4)
    private String codigoPostal;

    @OneToMany(mappedBy = "sucursalOrigen", fetch = FetchType.LAZY)
    private List<RutaEnvio> rutasOrigen;

    @OneToMany(mappedBy = "sucursalDestino", fetch = FetchType.LAZY)
    private List<RutaEnvio> rutasDestino;

    public Sucursal() {}

    public Sucursal(String nombre, String ciudad, String codigoPostal) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.codigoPostal = codigoPostal;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }
    public String getCodigoPostal() { return codigoPostal; }
    public void setCodigoPostal(String codigoPostal) { this.codigoPostal = codigoPostal; }
    public List<RutaEnvio> getRutasOrigen() { return rutasOrigen; }
    public void setRutasOrigen(List<RutaEnvio> rutasOrigen) { this.rutasOrigen = rutasOrigen; }
    public List<RutaEnvio> getRutasDestino() { return rutasDestino; }
    public void setRutasDestino(List<RutaEnvio> rutasDestino) { this.rutasDestino = rutasDestino; }
}