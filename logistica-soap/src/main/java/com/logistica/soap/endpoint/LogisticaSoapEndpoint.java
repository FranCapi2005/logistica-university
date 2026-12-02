package com.logistica.soap.endpoint;

import com.logistica.backend.domain.Envio;
import com.logistica.backend.domain.EstadoRuta;
import com.logistica.backend.domain.RutaEnvio;
import com.logistica.backend.domain.Transportista;
import com.logistica.backend.service.EnvioService;
import com.logistica.backend.service.RutaEnvioService;
import com.logistica.backend.service.TransportistaService;
import com.logistica.backend.service.impl.EnvioServiceImpl;
import com.logistica.backend.service.impl.RutaEnvioServiceImpl;
import com.logistica.backend.service.impl.TransportistaServiceImpl;
import com.logistica.soap.validator.SoapValidator;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

/**
 * Endpoint SOAP que expone las operaciones de logística.
 * Delegado a la capa de servicio del backend.
 */
@WebService(serviceName = "LogisticaSoapService",
        portName = "LogisticaSoapPort",
        targetNamespace = "http://soap.logistica.com/")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL)
public class LogisticaSoapEndpoint {

    private final EnvioService envioService = new EnvioServiceImpl();
    private final TransportistaService transportistaService = new TransportistaServiceImpl();
    private final RutaEnvioService rutaService = new RutaEnvioServiceImpl();
    private final SoapValidator validator = new SoapValidator();

    @WebMethod
    @WebResult(name = "envioResponse")
    public EnvioResponse registrarEnvio(@WebParam(name = "registrarEnvio") EnvioRequest request) {
        validator.validarEnvioRequest(request);

        Transportista transportista = transportistaService.findByCuit(request.getTransportistaCuit());
        if (transportista == null) {
            throw new RuntimeException("Transportista no encontrado con CUIT: " + request.getTransportistaCuit());
        }

        Envio envio = new Envio();
        envio.setCodigoSeguimiento(request.getCodigoSeguimiento());
        envio.setPesoTotal(request.getPesoTotal());
        envio.setTransportista(transportista);

        envio = envioService.save(envio);

        return new EnvioResponse(envio.getId(), envio.getCodigoSeguimiento(),
                "PENDIENTE",
                "Envío registrado correctamente");
    }

    @WebMethod
    @WebResult(name = "envioResponse")
    public EnvioResponse obtenerEnvio(@WebParam(name = "obtenerEnvio") String codigoSeguimiento) {
        Envio envio = envioService.findByCodigoSeguimiento(codigoSeguimiento);
        if (envio == null) {
            throw new RuntimeException("Envío no encontrado: " + codigoSeguimiento);
        }
        return new EnvioResponse(envio.getId(), envio.getCodigoSeguimiento(),
                "PENDIENTE",
                "Envío encontrado");
    }

    @WebMethod
    @WebResult(name = "rutaEstadoResponse")
    public RutaEstadoResponse actualizarEstadoRuta(@WebParam(name = "actualizarEstadoRuta") RutaEstadoRequest request) {
        validator.validarRutaEstadoRequest(request);

        RutaEnvio ruta = rutaService.findById(request.getRutaId());
        if (ruta == null) {
            throw new RuntimeException("Ruta no encontrada con id: " + request.getRutaId());
        }

        EstadoRuta nuevoEstado;
        try {
            nuevoEstado = EstadoRuta.valueOf(request.getEstado());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Estado inválido: " + request.getEstado());
        }

        // Bloqueo optimista
        if (!request.getVersion().equals(ruta.getVersion())) {
            throw new RuntimeException("Conflicto de versión: la ruta fue modificada por otro usuario");
        }

        ruta.setEstado(nuevoEstado);
        ruta = rutaService.update(ruta);

        return new RutaEstadoResponse(ruta.getId(), ruta.getEstado().toString(),
                ruta.getVersion(), "Estado de ruta actualizado");
    }
}
