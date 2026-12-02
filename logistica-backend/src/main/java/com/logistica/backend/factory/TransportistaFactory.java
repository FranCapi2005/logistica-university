package com.logistica.backend.factory;

import com.logistica.backend.domain.TipoTransporte;
import com.logistica.backend.domain.Transportista;

/**
 * Fábrica que construye instancias de {@link Transportista} a partir de datos
 * primitivos, sin depender de DTOs de capa de transporte.
 */
public class TransportistaFactory {

    private TransportistaFactory() {
        // utilidad estática
    }

    public static Transportista crear(String cuit, TipoTransporte tipoTransporte) {
        Transportista t = new Transportista();
        t.setCuit(cuit);
        t.setTipoTransporte(tipoTransporte);
        return t;
    }
}
