package com.logistica.backend.service.impl;

import com.logistica.backend.dao.RutaEnvioDAO;
import com.logistica.backend.dao.impl.RutaEnvioDAOImpl;
import com.logistica.backend.domain.RutaEnvio;
import com.logistica.backend.service.GenericService;
import com.logistica.backend.service.RutaEnvioService;

/**
 * Servicio de dominio de {@link RutaEnvio}. Incluye control de bloqueo
 * optimista mediante el campo {@code version}.
 */
public class RutaEnvioServiceImpl implements RutaEnvioService {

    private final RutaEnvioDAO dao;

    public RutaEnvioServiceImpl() {
        this.dao = new RutaEnvioDAOImpl();
    }

    @Override
    public RutaEnvio findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<RutaEnvio> findAll() {
        return dao.findAll();
    }

    @Override
    public RutaEnvio save(RutaEnvio entity) {
        if (entity.getEnvio() == null || entity.getEnvio().getId() == null) {
            throw new IllegalArgumentException("El envío es obligatorio");
        }
        if (entity.getSucursalOrigen() == null || entity.getSucursalOrigen().getId() == null) {
            throw new IllegalArgumentException("La sucursal de origen es obligatoria");
        }
        if (entity.getSucursalDestino() == null || entity.getSucursalDestino().getId() == null) {
            throw new IllegalArgumentException("La sucursal de destino es obligatoria");
        }
        if (entity.getOrden() == null) {
            throw new IllegalArgumentException("El orden es obligatorio");
        }
        if (entity.getEstado() == null) {
            throw new IllegalArgumentException("El estado es obligatorio");
        }
        return dao.save(entity);
    }

    @Override
    public RutaEnvio update(RutaEnvio entity) {
        if (entity.getId() == null) {
            throw new IllegalArgumentException("El ID es obligatorio para actualizar");
        }
        if (entity.getVersion() == null) {
            throw new IllegalStateException(
                    "Falta versión para actualizar (bloqueo optimista): ruta " + entity.getId());
        }
        return dao.update(entity);
    }

    @Override
    public void delete(Long id) {
        dao.deleteById(id);
    }

    @Override
    public Long count() {
        return dao.count();
    }

    @Override
    public RutaEnvio findByEnvioYOrden(Long envioId, Integer orden) {
        return dao.findByEnvioYOrden(envioId, orden);
    }
}
