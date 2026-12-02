package com.logistica.backend.service.impl;

import com.logistica.backend.dao.IncidenciaEnvioDAO;
import com.logistica.backend.dao.impl.IncidenciaEnvioDAOImpl;
import com.logistica.backend.domain.IncidenciaEnvio;
import com.logistica.backend.service.GenericService;
import com.logistica.backend.service.IncidenciaEnvioService;

/**
 * Servicio de dominio de {@link IncidenciaEnvio}.
 */
public class IncidenciaEnvioServiceImpl implements IncidenciaEnvioService {

    private final IncidenciaEnvioDAO dao;

    public IncidenciaEnvioServiceImpl() {
        this.dao = new IncidenciaEnvioDAOImpl();
    }

    @Override
    public IncidenciaEnvio findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<IncidenciaEnvio> findAll() {
        return dao.findAll();
    }

    @Override
    public IncidenciaEnvio save(IncidenciaEnvio entity) {
        if (entity.getEnvio() == null || entity.getEnvio().getId() == null) {
            throw new IllegalArgumentException("El envío es obligatorio");
        }
        if (entity.getDescripcion() == null || entity.getDescripcion().trim().isEmpty()) {
            throw new IllegalArgumentException("La descripción es obligatoria");
        }
        if (entity.getDescripcion().length() > 255) {
            throw new IllegalArgumentException(
                    "La descripción no puede exceder 255 caracteres");
        }
        if (entity.getFechaRegistro() == null) {
            entity.setFechaRegistro(java.time.LocalDateTime.now());
        }
        if (entity.getBloqueante() == null) {
            entity.setBloqueante(false);
        }
        if (entity.getResuelta() == null) {
            entity.setResuelta(false);
        }
        return dao.save(entity);
    }

    @Override
    public IncidenciaEnvio update(IncidenciaEnvio entity) {
        if (entity.getId() == null) {
            throw new IllegalArgumentException("El ID es obligatorio para actualizar");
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
}
