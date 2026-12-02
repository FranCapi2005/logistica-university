package com.logistica.backend.dao;

import com.logistica.backend.domain.Transportista;

/**
 * Contrato de acceso a datos de {@link Transportista}.
 */
public interface TransportistaDAO extends GenericDAO<Transportista, Long> {

    Transportista findByCuit(String cuit);
}
