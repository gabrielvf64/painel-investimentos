package br.com.box.investimentos.exception.mapper;

import br.com.box.investimentos.exception.CustomErrorMessage;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

public abstract class BaseExceptionMapper<T extends Throwable> {

    protected final UriInfo uriInfo;
    protected final ContainerRequestContext requestContext;

    protected BaseExceptionMapper(UriInfo uriInfo, ContainerRequestContext requestContext) {
        this.uriInfo = uriInfo;
        this.requestContext = requestContext;
    }

    protected CustomErrorMessage buildError(Response.Status status, String message) {
        return new CustomErrorMessage(uriInfo, requestContext.getMethod(), status, message);
    }

    protected CustomErrorMessage buildError(Response.Status status, String message, java.util.Map<String, String> fieldErrors) {
        return new CustomErrorMessage(uriInfo, requestContext.getMethod(), status, message, fieldErrors);
    }
}
