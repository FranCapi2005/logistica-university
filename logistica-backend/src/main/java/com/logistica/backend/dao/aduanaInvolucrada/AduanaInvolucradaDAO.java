package com.logistica.backend.dao;

import com.logistica.backend.domain.AduanaInvolucrada;

public interface AduanaInvolucradaDAO extends GenericDAO<AduanaInvolucrada, Long> {

    AduanaInvolucrada findByCodigoAduana(String codigoAduana);
}
