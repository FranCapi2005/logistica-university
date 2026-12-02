package com.logistica.rest.exception;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

/**
 * Mapper de {@link BusinessException} a HTTP 409 Conflict.
 */
@Provider
public class BusinessExceptionMapper implements ExceptionMapper<BusinessException> {

    @Override
    public Response toResponse(BusinessException ex) {
        ErrorDTO error = new ErrorDTO(409, ex.getCodigo(), ex.getMensaje());
        return Response.status(Response.Status.CONFLICT)
                .entity(error)
                .build();
    }
}
