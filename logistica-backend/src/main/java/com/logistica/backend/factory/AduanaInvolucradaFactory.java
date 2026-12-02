package com.logistica.backend.factory;

import com.logistica.backend.domain.AduanaInvolucrada;

/**
 * Fábrica que construye instancias de {@link AduanaInvolucrada} a partir de
 * datos primitivos, sin depender de DTOs de capa de transporte.
 */
public class AduanaInvolucradaFactory {

    private AduanaInvolucradaFactory() {
        // utilidad estática
    }

    public static AduanaInvolucrada crear(String codigoAduana, String pais) {
        AduanaInvolucrada a = new AduanaInvolucrada();
        a.setCodigoAduana(codigoAduana);
        a.setPais(pais);
        return a;
    }
}
