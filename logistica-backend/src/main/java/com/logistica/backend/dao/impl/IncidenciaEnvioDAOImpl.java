package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.dao.IncidenciaEnvioDAO;
import com.logistica.backend.domain.IncidenciaEnvio;

/**
 * Implementación de acceso a datos de {@link IncidenciaEnvio}.
 */
public class IncidenciaEnvioDAOImpl extends GenericDAOImpl<IncidenciaEnvio, Long>
        implements IncidenciaEnvioDAO {

    public IncidenciaEnvioDAOImpl() {
        super(IncidenciaEnvio.class);
    }
}
