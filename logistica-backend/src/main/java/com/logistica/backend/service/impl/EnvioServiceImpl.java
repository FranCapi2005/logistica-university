package com.logistica.backend.service.impl;

import com.logistica.backend.dao.EnvioDAO;
import com.logistica.backend.dao.impl.EnvioDAOImpl;
import com.logistica.backend.domain.Envio;
import com.logistica.backend.service.EnvioService;
import com.logistica.backend.service.GenericService;
import java.time.LocalDateTime;

/**
 * Servicio de dominio de {@link Envio}.
 */
public class EnvioServiceImpl implements EnvioService {

    private final EnvioDAO dao;

    public EnvioServiceImpl() {
        this.dao = new EnvioDAOImpl();
    }

    @Override
    public Envio findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<Envio> findAll() {
        return dao.findAll();
    }

    @Override
    public Envio save(Envio entity) {
        if (entity.getCodigoSeguimiento() == null
                || entity.getCodigoSeguimiento().trim().isEmpty()) {
            throw new IllegalArgumentException("El código de seguimiento es obligatorio");
        }
        if (entity.getCodigoSeguimiento().length() != 12) {
            throw new IllegalArgumentException(
                    "El código de seguimiento debe tener exactamente 12 caracteres");
        }
        if (entity.getFechaCreacion() == null) {
            entity.setFechaCreacion(LocalDateTime.now());
        }
        if (entity.getTransportista() == null || entity.getTransportista().getId() == null) {
            throw new IllegalArgumentException("El transportista es obligatorio");
        }
        Envio existente = dao.findByCodigoSeguimiento(entity.getCodigoSeguimiento());
        if (existente != null && !existente.getId().equals(entity.getId())) {
            throw new IllegalStateException(
                    "Ya existe un envío con código " + entity.getCodigoSeguimiento());
        }
        return dao.save(entity);
    }

    @Override
    public Envio update(Envio entity) {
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

    @Override
    public Envio findByCodigoSeguimiento(String codigoSeguimiento) {
        return dao.findByCodigoSeguimiento(codigoSeguimiento);
    }
}
