package com.logistica.backend.dao;

import java.io.Serializable;
import java.util.List;

/**
 * Contrato genérico de operaciones CRUD para cualquier entidad.
 */
public interface GenericDAO<T, ID extends Serializable> {

    T findById(ID id);

    List<T> findAll();

    T save(T entity);

    T update(T entity);

    void delete(T entity);

    void deleteById(ID id);

    Long count();
}
