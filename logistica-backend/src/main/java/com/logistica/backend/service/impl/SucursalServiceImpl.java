package com.logistica.backend.service.impl;

import com.logistica.backend.dao.SucursalDAO;
import com.logistica.backend.dao.impl.SucursalDAOImpl;
import com.logistica.backend.domain.Sucursal;
import com.logistica.backend.service.GenericService;
import com.logistica.backend.service.SucursalService;

/**
 * Servicio de dominio de {@link Sucursal}.
 */
public class SucursalServiceImpl implements SucursalService {

    private final SucursalDAO dao;

    public SucursalServiceImpl() {
        this.dao = new SucursalDAOImpl();
    }

    @Override
    public Sucursal findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<Sucursal> findAll() {
        return dao.findAll();
    }

    @Override
    public Sucursal save(Sucursal entity) {
        if (entity.getNombre() == null || entity.getNombre().trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la sucursal es obligatorio");
        }
        if (entity.getNombre().length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }
        return dao.save(entity);
    }

    @Override
    public Sucursal update(Sucursal entity) {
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
    public Sucursal findByCodigoPostal(String codigoPostal) {
        return dao.findByCodigoPostal(codigoPostal);
    }
}
