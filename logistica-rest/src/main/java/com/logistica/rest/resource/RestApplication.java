package com.logistica.rest.resource;

import com.logistica.rest.exception.BusinessExceptionMapper;
import org.glassfish.jersey.server.ResourceConfig;
import org.glassfish.jersey.jackson.JacksonFeature;

/**
 * Configuración de la aplicación JAX-RS. Registra los paquetes de recursos
 * y los proveedores (ExceptionMapper, Jackson JSON).
 */
public class RestApplication extends ResourceConfig {

    public RestApplication() {
        packages("com.logistica.rest.resource");
        register(BusinessExceptionMapper.class);
        register(JacksonFeature.class);
    }
}
