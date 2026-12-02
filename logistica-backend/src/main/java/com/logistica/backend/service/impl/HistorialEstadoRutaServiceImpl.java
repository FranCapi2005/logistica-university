package com.logistica.backend.service.impl;

import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.dao.HistorialEstadoRutaDAO;
import com.logistica.backend.dao.impl.HistorialEstadoRutaDAOImpl;
import com.logistica.backend.domain.HistorialEstadoRuta;
import com.logistica.backend.service.GenericService;
import com.logistica.backend.service.HistorialEstadoRutaService;

/**
 * Servicio de dominio de {@link HistorialEstadoRuta}.
 */
public class HistorialEstadoRutaServiceImpl implements HistorialEstadoRutaService {

    private final HistorialEstadoRutaDAO dao;

    public HistorialEstadoRutaServiceImpl() {
        this.dao = new HistorialEstadoRutaDAOImpl();
    }

    @Override
    public HistorialEstadoRuta findById(Long id) {
        return dao.findById(id);
    }

    @Override
    public java.util.List<HistorialEstadoRuta> findAll() {
        return dao.findAll();
    }

    @Override
    public HistorialEstadoRuta save(HistorialEstadoRuta entity) {
        if (entity.getRuta() == null || entity.getRuta().getId() == null) {
            throw new IllegalArgumentException("La ruta es obligatoria");
        }
        if (entity.getEstadoAnterior() == null) {
            throw new IllegalArgumentException("El estado anterior es obligatorio");
        }
        if (entity.getEstadoNuevo() == null) {
            throw new IllegalArgumentException("El estado nuevo es obligatorio");
        }
        if (entity.getFechaCambio() == null) {
            entity.setFechaCambio(java.time.LocalDateTime.now());
        }
        return dao.save(entity);
    }

    @Override
    public HistorialEstadoRuta update(HistorialEstadoRuta entity) {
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
