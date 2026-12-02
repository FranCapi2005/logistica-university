package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.dao.RutaEnvioDAO;
import com.logistica.backend.domain.RutaEnvio;
import javax.persistence.NoResultException;

/**
 * Implementación de acceso a datos de {@link RutaEnvio}.
 */
public class RutaEnvioDAOImpl extends GenericDAOImpl<RutaEnvio, Long>
        implements RutaEnvioDAO {

    public RutaEnvioDAOImpl() {
        super(RutaEnvio.class);
    }

    @Override
    public RutaEnvio findByEnvioYOrden(Long envioId, Integer orden) {
        try {
            return (RutaEnvio) em()
                    .createQuery("SELECT r FROM RutaEnvio r "
                            + "WHERE r.envio.id = :envioId AND r.orden = :orden")
                    .setParameter("envioId", envioId)
                    .setParameter("orden", orden)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }
}
