package com.logistica.backend.service;

import java.io.Serializable;
import java.util.List;

/**
 * Contrato genérico de servicios de dominio.
 */
public interface GenericService<T, ID extends Serializable> {

    T findById(ID id);

    List<T> findAll();

    T save(T entity);

    T update(T entity);

    void delete(ID id);

    Long count();
}
