package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.EnvioDAO;
import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.domain.Envio;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;

/**
 * Implementación de acceso a datos de {@link Envio}.
 */
public class EnvioDAOImpl extends GenericDAOImpl<Envio, Long> implements EnvioDAO {

    public EnvioDAOImpl() {
        super(Envio.class);
    }

    @Override
    public Envio findByCodigoSeguimiento(String codigoSeguimiento) {
        try {
            return (Envio) em()
                    .createQuery("SELECT e FROM Envio e WHERE e.codigoSeguimiento = :codigoSeguimiento")
                    .setParameter("codigoSeguimiento", codigoSeguimiento)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (NonUniqueResultException e) {
            throw new IllegalStateException(
                    "Más de un envío con código " + codigoSeguimiento, e);
        }
    }
}
