package com.logistica.rest.resource;

import com.logistica.backend.domain.EstadoRuta;
import com.logistica.backend.domain.Envio;
import com.logistica.backend.domain.Transportista;
import com.logistica.backend.service.EnvioService;
import com.logistica.backend.service.RutaEnvioService;
import com.logistica.backend.service.TransportistaService;
import com.logistica.backend.service.impl.EnvioServiceImpl;
import com.logistica.backend.service.impl.RutaEnvioServiceImpl;
import com.logistica.backend.service.impl.TransportistaServiceImpl;
import com.logistica.rest.dto.EnvioDTO;
import com.logistica.rest.dto.EnvioRequestDTO;
import com.logistica.rest.exception.ErrorDTO;
import com.logistica.rest.dto.PaginatedEnvioDTO;
import com.logistica.rest.dto.RutaEstadoDTO;
import com.logistica.rest.dto.RutaEnvioDTO;
import com.logistica.rest.dto.TransportistaDTO;
import com.logistica.rest.dto.IncidenciaEnvioDTO;
import com.logistica.rest.dto.AduanaInvolucradaDTO;
import com.logistica.rest.exception.BusinessException;
import com.logistica.backend.domain.RutaEnvio;
import com.logistica.backend.service.IncidenciaEnvioService;
import com.logistica.backend.service.impl.IncidenciaEnvioServiceImpl;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Recurso REST para gestión de envíos.
 * <p>
 * Endpoints:
 * <ul>
 *   <li>POST /api/envios — registrar un envío (R1)</li>
 *   <li>GET /api/envios — listar envíos paginados (R2)</li>
 *   <li>GET /api/envios/{id} — obtener un envío por id</li>
 * </ul>
 */
@Path("/envios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EnvioResource {

    private final EnvioService envioService = new EnvioServiceImpl();
    private final TransportistaService transportistaService = new TransportistaServiceImpl();
    private final IncidenciaEnvioService incidenciaService = new IncidenciaEnvioServiceImpl();

    @POST
    public Response registrarEnvio(EnvioRequestDTO request) {
        if (request.getCodigoSeguimiento() == null
                || request.getCodigoSeguimiento().trim().isEmpty()) {
            throw new BusinessException("RN1", "El código de seguimiento es obligatorio");
        }
        if (request.getCodigoSeguimiento().length() != 12) {
            throw new BusinessException("RN1",
                    "El código de seguimiento debe tener exactamente 12 caracteres");
        }
        if (envioService.findByCodigoSeguimiento(request.getCodigoSeguimiento()) != null) {
            throw new BusinessException("RN1",
                    "Ya existe un envío con código de seguimiento " + request.getCodigoSeguimiento());
        }
        if (request.getTransportistaCuit() == null
                || request.getTransportistaCuit().trim().isEmpty()) {
            throw new BusinessException("RN1", "El CUIT del transportista es obligatorio");
        }
        Transportista transportista = transportistaService.findByCuit(request.getTransportistaCuit());
        if (transportista == null) {
            throw new BusinessException("RN1",
                    "No existe transportista con CUIT " + request.getTransportistaCuit());
        }

        Envio envio = new Envio();
        envio.setCodigoSeguimiento(request.getCodigoSeguimiento());
        envio.setPesoTotal(request.getPesoTotal());
        envio.setTransportista(transportista);
        envio = envioService.save(envio);

        return Response.status(Response.Status.CREATED)
                .entity(toDto(envio))
                .build();
    }

    @GET
    public Response listarEnvios(
            @DefaultValue("0") @QueryParam("page") int page,
            @DefaultValue("20") @QueryParam("size") int size) {

        if (page < 0) {
            page = 0;
        }
        if (size < 1) {
            size = 20;
        }
        if (size > 100) {
            size = 100;
        }

        List<Envio> todos = envioService.findAll();
        long total = todos.size();
        int from = page * size;
        int to = Math.min(from + size, (int) total);
        List<EnvioDTO> pageContent;
        if (from > total) {
            pageContent = java.util.Collections.emptyList();
        } else {
            pageContent = todos.subList(from, to).stream()
                    .map(this::toDto)
                    .collect(Collectors.toList());
        }

        PaginatedEnvioDTO response = new PaginatedEnvioDTO(pageContent, page, size, total);
        return Response.ok(response).build();
    }

    @GET
    @Path("/{id}")
    public Response obtenerEnvio(@PathParam("id") Long id) {
        Envio envio = envioService.findById(id);
        if (envio == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorDTO(404, "ENVIO_NO_ENCONTRADO",
                            "No existe envío con id " + id))
                    .build();
        }
        return Response.ok(toDto(envio)).build();
    }

    @GET
    @Path("/{envioId}/incidencias")
    public Response listarIncidencias(@PathParam("envioId") Long envioId,
                                      @DefaultValue("false") @QueryParam("bloqueante") boolean bloqueante) {
        Envio envio = envioService.findById(envioId);
        if (envio == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(new ErrorDTO(404, "ENVIO_NO_ENCONTRADO",
                            "No existe envío con id " + envioId))
                    .build();
        }
        List<IncidenciaEnvioDTO> incidencias = incidenciaService.findAll().stream()
                .filter(i -> i.getEnvio() != null && i.getEnvio().getId().equals(envioId))
                .filter(i -> !bloqueante || Boolean.TRUE.equals(i.getBloqueante()))
                .map(this::toDto)
                .collect(Collectors.toList());
        return Response.ok(incidencias).build();
    }

    private EnvioDTO toDto(Envio envio) {
        EnvioDTO dto = new EnvioDTO();
        dto.setId(envio.getId());
        dto.setCodigoSeguimiento(envio.getCodigoSeguimiento());
        dto.setFechaCreacion(envio.getFechaCreacion());
        dto.setPesoTotal(envio.getPesoTotal());
        if (envio.getTransportista() != null) {
            TransportistaDTO tdto = new TransportistaDTO();
            tdto.setId(envio.getTransportista().getId());
            tdto.setCuit(envio.getTransportista().getCuit());
            tdto.setTipoTransporte(envio.getTransportista().getTipoTransporte());
            dto.setTransportista(tdto);
        }
        if (envio.getRutas() != null) {
            dto.setRutas(envio.getRutas().stream().map(this::toDto).collect(Collectors.toList()));
        }
        if (envio.getIncidencias() != null) {
            dto.setIncidencias(envio.getIncidencias().stream()
                    .map(this::toDto).collect(Collectors.toList()));
        }
        if (envio.getAduanas() != null) {
            dto.setAduanas(envio.getAduanas().stream().map(this::toDto).collect(Collectors.toList()));
        }
        return dto;
    }

    private RutaEnvioDTO toDto(RutaEnvio ruta) {
        RutaEnvioDTO dto = new RutaEnvioDTO();
        dto.setId(ruta.getId());
        dto.setEnvioId(ruta.getEnvio() != null ? ruta.getEnvio().getId() : null);
        dto.setSucursalOrigenId(ruta.getSucursalOrigen() != null ? ruta.getSucursalOrigen().getId() : null);
        dto.setSucursalDestinoId(ruta.getSucursalDestino() != null ? ruta.getSucursalDestino().getId() : null);
        dto.setOrden(ruta.getOrden());
        dto.setEstado(ruta.getEstado());
        dto.setVersion(ruta.getVersion());
        return dto;
    }

    private IncidenciaEnvioDTO toDto(com.logistica.backend.domain.IncidenciaEnvio incidencia) {
        IncidenciaEnvioDTO dto = new IncidenciaEnvioDTO();
        dto.setId(incidencia.getId());
        dto.setEnvioId(incidencia.getEnvio() != null ? incidencia.getEnvio().getId() : null);
        dto.setDescripcion(incidencia.getDescripcion());
        dto.setFechaRegistro(incidencia.getFechaRegistro());
        dto.setBloqueante(incidencia.getBloqueante());
        dto.setResuelta(incidencia.getResuelta());
        return dto;
    }

    private com.logistica.rest.dto.AduanaInvolucradaDTO toDto(com.logistica.backend.domain.AduanaInvolucrada a) {
        com.logistica.rest.dto.AduanaInvolucradaDTO dto = new com.logistica.rest.dto.AduanaInvolucradaDTO();
        dto.setId(a.getId());
        dto.setCodigoAduana(a.getCodigoAduana());
        dto.setPais(a.getPais());
        return dto;
    }
}
