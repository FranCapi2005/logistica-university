package com.logistica.backend.service.impl;

import com.logistica.backend.dao.TransportistaDAO;
import com.logistica.backend.dao.impl.TransportistaDAOImpl;
import com.logistica.backend.domain.Transportista;
import com.logistica.backend.service.GenericService;
import com.logistica.backend.service.TransportistaService;

/**
 * Servicio de dominio de {@link Transportista}. Orquesta el DAO y aplica reglas
 * de negocio transversales (validación de unicidad de CUIT, etc.).
 */
public class TransportistaServiceImpl implements TransportistaService {

    private final TransportistaDAO dao;

    public TransportistaServiceImpl() {
        this.dao = new TransportistaDAOImpl();
    }

    @Override
    public Transportista findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<Transportista> findAll() {
        return dao.findAll();
    }

    @Override
    public Transportista save(Transportista entity) {
        if (entity.getCuit() == null || entity.getCuit().trim().isEmpty()) {
            throw new IllegalArgumentException("El CUIT es obligatorio");
        }
        if (entity.getTipoTransporte() == null) {
            throw new IllegalArgumentException("El tipo de transporte es obligatorio");
        }
        Transportista existente = dao.findByCuit(entity.getCuit());
        if (existente != null && !existente.getId().equals(entity.getId())) {
            throw new IllegalStateException("Ya existe un transportista con CUIT " + entity.getCuit());
        }
        return dao.save(entity);
    }

    @Override
    public Transportista update(Transportista entity) {
        if (entity.getId() == null) {
            throw new IllegalArgumentException("El ID es obligatorio para actualizar");
        }
        Transportista existente = dao.findByCuit(entity.getCuit());
        if (existente != null && !existente.getId().equals(entity.getId())) {
            throw new IllegalStateException("Ya existe un transportista con CUIT " + entity.getCuit());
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
    public Transportista findByCuit(String cuit) {
        return dao.findByCuit(cuit);
    }
}
