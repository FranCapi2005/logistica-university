package com.logistica.backend.dao;

import com.logistica.backend.domain.RutaEnvio;

/**
 * Contrato de acceso a datos de {@link RutaEnvio}.
 */
public interface RutaEnvioDAO extends GenericDAO<RutaEnvio, Long> {

    RutaEnvio findByEnvioYOrden(Long envioId, Integer orden);
}
