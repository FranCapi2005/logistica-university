package com.logistica.backend.service;

import com.logistica.backend.domain.RutaEnvio;

/**
 * Contrato de servicio de dominio de {@link RutaEnvio}.
 */
public interface RutaEnvioService extends GenericService<RutaEnvio, Long> {

    RutaEnvio findByEnvioYOrden(Long envioId, Integer orden);
}
