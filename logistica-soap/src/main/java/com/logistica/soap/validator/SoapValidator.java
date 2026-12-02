package com.logistica.soap.validator;

import com.logistica.soap.endpoint.EnvioRequest;
import com.logistica.soap.endpoint.RutaEstadoRequest;

/**
 * Validador de peticiones SOAP. Centraliza las reglas de negocio de entrada
 * para el servicio web SOAP.
 */
public class SoapValidator {

    public void validarEnvioRequest(EnvioRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("La petición de envío no puede ser nula");
        }
        if (request.getCodigoSeguimiento() == null
                || request.getCodigoSeguimiento().trim().isEmpty()) {
            throw new IllegalArgumentException("El código de seguimiento es obligatorio");
        }
        if (request.getCodigoSeguimiento().length() != 12) {
            throw new IllegalArgumentException(
                    "El código de seguimiento debe tener exactamente 12 caracteres");
        }
        if (request.getPesoTotal() == null || request.getPesoTotal() <= 0) {
            throw new IllegalArgumentException("El peso total debe ser mayor a cero");
        }
        if (request.getTransportistaCuit() == null
                || request.getTransportistaCuit().trim().isEmpty()) {
            throw new IllegalArgumentException("El CUIT del transportista es obligatorio");
        }
        if (request.getTransportistaCuit().length() != 11) {
            throw new IllegalArgumentException("El CUIT debe tener exactamente 11 caracteres");
        }
    }

    public void validarRutaEstadoRequest(RutaEstadoRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("La petición de estado de ruta no puede ser nula");
        }
        if (request.getRutaId() == null) {
            throw new IllegalArgumentException("El id de ruta es obligatorio");
        }
        if (request.getEstado() == null || request.getEstado().trim().isEmpty()) {
            throw new IllegalArgumentException("El estado es obligatorio");
        }
        if (request.getVersion() == null) {
            throw new IllegalArgumentException("La versión es obligatoria (bloqueo optimista)");
        }
    }
}
