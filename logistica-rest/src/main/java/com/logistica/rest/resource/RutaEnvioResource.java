package com.logistica.rest.resource;

import com.logistica.backend.domain.EstadoRuta;
import com.logistica.backend.domain.RutaEnvio;
import com.logistica.backend.service.RutaEnvioService;
import com.logistica.backend.service.impl.RutaEnvioServiceImpl;
import com.logistica.rest.exception.ErrorDTO;
import com.logistica.rest.dto.RutaEnvioDTO;
import com.logistica.rest.dto.RutaEstadoDTO;
import com.logistica.rest.exception.BusinessException;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

/**
 * Recurso REST para gestión de rutas de envío.
 * <p>
 * Endpoints:
 * <ul>
 *   <li>PUT /api/rutas/{id}/estado — actualizar estado de una ruta con
 *   control de bloqueo optimista (R3)</li>
 * </ul>
 */
@Path("/rutas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RutaEnvioResource {

    private final RutaEnvioService rutaService = new RutaEnvioServiceImpl();

    @PUT
    @Path("/{id}/estado")
    public Response actualizarEstado(@PathParam("id") Long id, RutaEstadoDTO request) {
        if (request == null || request.getEstado() == null) {
            throw new BusinessException("RN2", "El estado es obligatorio");
        }
        if (request.getVersion() == null) {
            throw new BusinessException("RN2", "La versión es obligatoria (bloqueo optimista)");
        }

        EstadoRuta nuevoEstado;
        try {
            nuevoEstado = EstadoRuta.valueOf(request.getEstado());
        } catch (IllegalArgumentException e) {
            throw new BusinessException("RN2", "Estado inválido: " + request.getEstado());
        }

        RutaEnvio ruta = rutaService.findById(id);
        if (ruta == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorDTO(404, "RUTA_NO_ENCONTRADA",
                            "No existe ruta con id " + id))
                    .build();
        }

        // Regla RN3: no se puede entregar una ruta con incidencias bloqueantes sin resolver
        if (nuevoEstado == EstadoRuta.ENTREGADO) {
            // Verificar incidencias bloqueantes no resueltas del envío
            boolean tieneBloqueante = ruta.getEnvio().getIncidencias().stream()
                    .anyMatch(i -> Boolean.TRUE.equals(i.getBloqueante())
                            && !Boolean.TRUE.equals(i.getResuelta()));
            if (tieneBloqueante) {
                throw new BusinessException("RN3",
                        "No se puede entregar la ruta: el envío tiene incidencias bloqueantes sin resolver");
            }
        }

        // Regla RN4: no se puede modificar una ruta ya entregada o cancelada
        if (ruta.getEstado() == EstadoRuta.ENTREGADO || ruta.getEstado() == EstadoRuta.CANCELADO) {
            throw new BusinessException("RN4",
                    "No se puede modificar el estado de una ruta ya " + ruta.getEstado());
        }

        // Bloqueo optimista: la versión enviada debe coincidir con la actual
        if (!request.getVersion().equals(ruta.getVersion())) {
            throw new BusinessException("RN2",
                    "Conflicto de versión: la ruta fue modificada por otro usuario. "
                            + "Versión actual: " + ruta.getVersion());
        }

        ruta.setEstado(nuevoEstado);
        ruta = rutaService.update(ruta);

        RutaEnvioDTO dto = new RutaEnvioDTO();
        dto.setId(ruta.getId());
        dto.setEnvioId(ruta.getEnvio() != null ? ruta.getEnvio().getId() : null);
        dto.setSucursalOrigenId(ruta.getSucursalOrigen() != null ? ruta.getSucursalOrigen().getId() : null);
        dto.setSucursalDestinoId(ruta.getSucursalDestino() != null ? ruta.getSucursalDestino().getId() : null);
        dto.setOrden(ruta.getOrden());
        dto.setEstado(ruta.getEstado());
        dto.setVersion(ruta.getVersion());

        return Response.ok(dto).build();
    }
}
