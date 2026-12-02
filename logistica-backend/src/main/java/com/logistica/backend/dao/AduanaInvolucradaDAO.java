package com.logistica.backend.dao;

import com.logistica.backend.domain.AduanaInvolucrada;

/**
 * Contrato de acceso a datos de {@link AduanaInvolucrada}.
 */
public interface AduanaInvolucradaDAO extends GenericDAO<AduanaInvolucrada, Long> {

    AduanaInvolucrada findByCodigoAduana(String codigoAduana);
}
