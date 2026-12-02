package com.logistica.backend.dao.impl;

import com.logistica.backend.dao.GenericDAOImpl;
import com.logistica.backend.dao.SucursalDAO;
import com.logistica.backend.domain.Sucursal;
import javax.persistence.NoResultException;
import javax.persistence.NonUniqueResultException;

/**
 * Implementación de acceso a datos de {@link Sucursal}.
 */
public class SucursalDAOImpl extends GenericDAOImpl<Sucursal, Long>
        implements SucursalDAO {

    public SucursalDAOImpl() {
        super(Sucursal.class);
    }

    @Override
    public Sucursal findByCodigoPostal(String codigoPostal) {
        try {
            return (Sucursal) em()
                    .createQuery("SELECT s FROM Sucursal s WHERE s.codigoPostal = :codigoPostal")
                    .setParameter("codigoPostal", codigoPostal)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        } catch (NonUniqueResultException e) {
            throw new IllegalStateException(
                    "Más de una sucursal con código postal " + codigoPostal, e);
        }
    }
}
