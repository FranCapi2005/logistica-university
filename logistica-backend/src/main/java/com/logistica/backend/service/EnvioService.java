package com.logistica.backend.service;

import com.logistica.backend.domain.Envio;

/**
 * Contrato de servicio de dominio de {@link Envio}.
 */
public interface EnvioService extends GenericService<Envio, Long> {

    Envio findByCodigoSeguimiento(String codigoSeguimiento);
}
