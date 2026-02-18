package org.example.exception;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;
import javax.ws.rs.NotAuthorizedException;

@Provider
public class UnautoriseRequestExceptionMapper implements ExceptionMapper<NotAuthorizedException> {
    @Override
    public Response toResponse(NotAuthorizedException  exception) {
        return Response.status(
                Response.Status.UNAUTHORIZED.getStatusCode()
        ).entity("Access non authorisé")
                .build();
    }


}
