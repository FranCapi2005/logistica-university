package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.dao.TransportistaDAO;
import com.logistica.backend.domain.Transportista;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;

/**
 * Implementación de acceso a datos de {@link Transportista}.
 */
public class TransportistaDAOImpl extends GenericDAOImpl<Transportista, Long>
        implements TransportistaDAO {

    public TransportistaDAOImpl() {
        super(Transportista.class);
    }

    @Override
    public Transportista findByCuit(String cuit) {
        try {
            return (Transportista) em()
                    .createQuery("SELECT t FROM Transportista t WHERE t.cuit = :cuit")
                    .setParameter("cuit", cuit)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (NonUniqueResultException e) {
            throw new IllegalStateException("Más de un transportista con CUIT " + cuit, e);
        }
    }
}
