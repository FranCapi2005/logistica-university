package com.logistica.backend.dao;

import com.logistica.backend.domain.Envio;

public interface EnvioDAO extends GenericDAO<Envio, Long> {

    Envio findByCodigoSeguimiento(String codigoSeguimiento);
}
