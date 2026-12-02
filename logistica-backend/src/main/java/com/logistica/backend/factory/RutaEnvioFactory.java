package com.logistica.backend.factory;

import com.logistica.backend.domain.EstadoRuta;
import com.logistica.backend.domain.Envio;
import com.logistica.backend.domain.RutaEnvio;
import com.logistica.backend.domain.Sucursal;

/**
 * Fábrica que construye instancias de {@link RutaEnvio} a partir de datos
 * primitivos, sin depender de DTOs de capa de transporte.
 */
public class RutaEnvioFactory {

    private RutaEnvioFactory() {
        // utilidad estática
    }

    public static RutaEnvio crear(Envio envio, Sucursal sucursalOrigen,
                                  Sucursal sucursalDestino, Integer orden,
                                  EstadoRuta estado) {
        RutaEnvio r = new RutaEnvio();
        r.setEnvio(envio);
        r.setSucursalOrigen(sucursalOrigen);
        r.setSucursalDestino(sucursalDestino);
        r.setOrden(orden);
        r.setEstado(estado);
        return r;
    }
}
