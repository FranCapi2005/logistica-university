package com.logistica.backend.factory;

import com.logistica.backend.domain.Sucursal;

/**
 * Fábrica que construye instancias de {@link Sucursal} a partir de datos
 * primitivos, sin depender de DTOs de capa de transporte.
 */
public class SucursalFactory {

    private SucursalFactory() {
        // utilidad estática
    }

    public static Sucursal crear(String nombre, String ciudad, String codigoPostal) {
        Sucursal s = new Sucursal();
        s.setNombre(nombre);
        s.setCiudad(ciudad);
        s.setCodigoPostal(codigoPostal);
        return s;
    }
}
