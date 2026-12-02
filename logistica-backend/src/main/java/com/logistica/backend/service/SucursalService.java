package com.logistica.backend.service;

import com.logistica.backend.domain.Sucursal;

/**
 * Contrato de servicio de dominio de {@link Sucursal}.
 */
public interface SucursalService extends GenericService<Sucursal, Long> {

    Sucursal findByCodigoPostal(String codigoPostal);
}
