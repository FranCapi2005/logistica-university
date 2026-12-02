package com.logistica.soap.client;

import com.logistica.soap.endpoint.EnvioRequest;
import com.logistica.soap.endpoint.EnvioResponse;
import com.logistica.soap.endpoint.LogisticaSoapEndpoint;
import com.logistica.soap.endpoint.RutaEstadoRequest;
import com.logistica.soap.endpoint.RutaEstadoResponse;

/**
 * Implementación del cliente SOAP que invoca el endpoint JAX-WS publicado
 * en el módulo logistica-soap.
 */
public class SoapClientImpl implements SoapClient {

    private final LogisticaSoapEndpoint endpoint;

    public SoapClientImpl(LogisticaSoapEndpoint endpoint) {
        this.endpoint = endpoint;
    }

    public SoapClientImpl() {
        this.endpoint = new LogisticaSoapEndpoint();
    }

    @Override
    public EnvioResponse registrarEnvio(String codigoSeguimiento, Double pesoTotal,
                                        String transportistaCuit) {
        EnvioRequest request = new EnvioRequest(codigoSeguimiento, pesoTotal, transportistaCuit);
        return endpoint.registrarEnvio(request);
    }

    @Override
    public EnvioResponse obtenerEnvio(String codigoSeguimiento) {
        return endpoint.obtenerEnvio(codigoSeguimiento);
    }

    @Override
    public RutaEstadoResponse actualizarEstadoRuta(Long rutaId, String estado, Long version) {
        RutaEstadoRequest request = new RutaEstadoRequest(rutaId, estado, version);
        return endpoint.actualizarEstadoRuta(request);
    }
}
