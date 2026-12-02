package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.AduanaInvolucradaDAO;
import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.domain.AduanaInvolucrada;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;

/**
 * Implementación de acceso a datos de {@link AduanaInvolucrada}.
 */
public class AduanaInvolucradaDAOImpl extends GenericDAOImpl<AduanaInvolucrada, Long>
        implements AduanaInvolucradaDAO {

    public AduanaInvolucradaDAOImpl() {
        super(AduanaInvolucrada.class);
    }

    @Override
    public AduanaInvolucrada findByCodigoAduana(String codigoAduana) {
        try {
            return (AduanaInvolucrada) em()
                    .createQuery("SELECT a FROM AduanaInvolucrada a "
                            + "WHERE a.codigoAduana = :codigoAduana")
                    .setParameter("codigoAduana", codigoAduana)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (NonUniqueResultException e) {
            throw new IllegalStateException(
                    "Más de una aduana con código " + codigoAduana, e);
        }
    }
}
