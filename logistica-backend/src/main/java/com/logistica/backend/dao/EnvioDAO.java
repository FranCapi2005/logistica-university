package com.logistica.backend.dao;

import com.logistica.backend.domain.Envio;

/**
 * Contrato de acceso a datos de {@link Envio}.
 */
public interface EnvioDAO extends GenericDAO<Envio, Long> {

    Envio findByCodigoSeguimiento(String codigoSeguimiento);
}
