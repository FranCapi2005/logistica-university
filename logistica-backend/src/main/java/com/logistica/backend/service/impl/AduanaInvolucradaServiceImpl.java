package com.logistica.backend.service.impl;

import com.logistica.backend.dao.AduanaInvolucradaDAO;
import com.logistica.backend.dao.impl.AduanaInvolucradaDAOImpl;
import com.logistica.backend.domain.AduanaInvolucrada;
import com.logistica.backend.service.AduanaInvolucradaService;
import com.logistica.backend.service.GenericService;

/**
 * Servicio de dominio de {@link AduanaInvolucrada}.
 */
public class AduanaInvolucradaServiceImpl implements AduanaInvolucradaService {

    private final AduanaInvolucradaDAO dao;

    public AduanaInvolucradaServiceImpl() {
        this.dao = new AduanaInvolucradaDAOImpl();
    }

    @Override
    public AduanaInvolucrada findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<AduanaInvolucrada> findAll() {
        return dao.findAll();
    }

    @Override
    public AduanaInvolucrada save(AduanaInvolucrada entity) {
        if (entity.getCodigoAduana() == null || entity.getCodigoAduana().trim().isEmpty()) {
            throw new IllegalArgumentException("El código de aduana es obligatorio");
        }
        if (entity.getCodigoAduana().length() != 6) {
            throw new IllegalArgumentException(
                    "El código de aduana debe tener exactamente 6 caracteres");
        }
        if (entity.getPais() == null || entity.getPais().trim().isEmpty()) {
            throw new IllegalArgumentException("El país es obligatorio");
        }
        AduanaInvolucrada existente = dao.findByCodigoAduana(entity.getCodigoAduana());
        if (existente != null && !existente.getId().equals(entity.getId())) {
            throw new IllegalStateException(
                    "Ya existe una aduana con código " + entity.getCodigoAduana());
        }
        return dao.save(entity);
    }

    @Override
    public AduanaInvolucrada update(AduanaInvolucrada entity) {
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
    public AduanaInvolucrada findByCodigoAduana(String codigoAduana) {
        return dao.findByCodigoAduana(codigoAduana);
    }
}
