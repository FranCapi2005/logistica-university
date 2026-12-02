package com.logistica.backend.service;

import com.logistica.backend.domain.Transportista;

/**
 * Contrato de servicio de dominio de {@link Transportista}.
 */
public interface TransportistaService extends GenericService<Transportista, Long> {

    Transportista findByCuit(String cuit);
}
