package com.logistica.backend.service;

import com.logistica.backend.domain.AduanaInvolucrada;

/**
 * Contrato de servicio de dominio de {@link AduanaInvolucrada}.
 */
public interface AduanaInvolucradaService extends GenericService<AduanaInvolucrada, Long> {

    AduanaInvolucrada findByCodigoAduana(String codigoAduana);
}
