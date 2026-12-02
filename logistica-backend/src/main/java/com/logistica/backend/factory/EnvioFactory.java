package com.logistica.backend.factory;

import com.logistica.backend.domain.Envio;
import com.logistica.backend.domain.Transportista;
import java.time.LocalDateTime;

/**
 * Fábrica que construye instancias de {@link Envio} a partir de datos
 * primitivos, sin depender de DTOs de capa de transporte.
 */
public class EnvioFactory {

    private EnvioFactory() {
        // utilidad estática
    }

    public static Envio crear(String codigoSeguimiento, Double pesoTotal,
                              Transportista transportista) {
        Envio e = new Envio();
        e.setCodigoSeguimiento(codigoSeguimiento);
        e.setFechaCreacion(LocalDateTime.now());
        e.setPesoTotal(pesoTotal);
        e.setTransportista(transportista);
        return e;
    }
}
