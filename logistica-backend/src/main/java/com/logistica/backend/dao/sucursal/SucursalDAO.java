package com.logistica.backend.dao;

import com.logistica.backend.domain.Sucursal;

/**
 * Contrato de acceso a datos de {@link Sucursal}.
 */
public interface SucursalDAO extends GenericDAO<Sucursal, Long> {

    Sucursal findByCodigoPostal(String codigoPostal);
}
