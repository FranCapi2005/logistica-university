package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.dao.HistorialEstadoRutaDAO;
import com.logistica.backend.domain.HistorialEstadoRuta;

public class HistorialEstadoRutaDAOImpl extends GenericDAOImpl<HistorialEstadoRuta, Long>
        implements HistorialEstadoRutaDAO {

    public HistorialEstadoRutaDAOImpl() {
        super(HistorialEstadoRuta.class);
    }
}
