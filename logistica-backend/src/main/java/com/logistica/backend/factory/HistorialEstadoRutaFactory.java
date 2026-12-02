package com.logistica.backend.factory;

import com.logistica.backend.domain.EstadoRuta;
import com.logistica.backend.domain.HistorialEstadoRuta;
import com.logistica.backend.domain.RutaEnvio;
import java.time.LocalDateTime;

/**
 * Fábrica que construye instancias de {@link HistorialEstadoRuta} a partir de
 * datos primitivos, sin depender de DTOs de capa de transporte.
 */
public class HistorialEstadoRutaFactory {

    private HistorialEstadoRutaFactory() {
        // utilidad estática
    }

    public static HistorialEstadoRuta crear(RutaEnvio ruta, EstadoRuta estadoAnterior,
                                            EstadoRuta estadoNuevo) {
        HistorialEstadoRuta h = new HistorialEstadoRuta();
        h.setRuta(ruta);
        h.setEstadoAnterior(estadoAnterior);
        h.setEstadoNuevo(estadoNuevo);
        h.setFechaCambio(LocalDateTime.now());
        return h;
    }
}
