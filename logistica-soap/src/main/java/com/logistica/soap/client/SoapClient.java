package com.logistica.soap.client;

import com.logistica.soap.endpoint.EnvioResponse;
import com.logistica.soap.endpoint.RutaEstadoResponse;

/**
 * Contrato del cliente SOAP. Permite consumir el servicio SOAP desde la capa
 * REST (u otro cliente) sin acoplarse a la implementación del endpoint.
 */
public interface SoapClient {

    EnvioResponse registrarEnvio(String codigoSeguimiento, Double pesoTotal,
                                 String transportistaCuit);

    EnvioResponse obtenerEnvio(String codigoSeguimiento);

    RutaEstadoResponse actualizarEstadoRuta(Long rutaId, String estado, Long version);
}
