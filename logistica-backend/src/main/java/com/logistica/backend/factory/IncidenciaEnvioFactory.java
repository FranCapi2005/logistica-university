package com.logistica.backend.factory;

import com.logistica.backend.domain.Envio;
import com.logistica.backend.domain.IncidenciaEnvio;
import java.time.LocalDateTime;

/**
 * Fábrica que construye instancias de {@link IncidenciaEnvio} a partir de datos
 * primitivos, sin depender de DTOs de capa de transporte.
 */
public class IncidenciaEnvioFactory {

    private IncidenciaEnvioFactory() {
        // utilidad estática
    }

    public static IncidenciaEnvio crear(Envio envio, String descripcion,
                                        Boolean bloqueante) {
        IncidenciaEnvio i = new IncidenciaEnvio();
        i.setEnvio(envio);
        i.setDescripcion(descripcion);
        i.setFechaRegistro(LocalDateTime.now());
        i.setBloqueante(bloqueante != null ? bloqueante : false);
        i.setResuelta(false);
        return i;
    }
}
