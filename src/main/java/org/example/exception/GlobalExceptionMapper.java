package org.example.exception;

import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import java.util.Map;
import javax.ws.rs.ext.Provider;
@Provider
public class GlobalExceptionMapper implements ExceptionMapper<Exception> {
    @Override
    public Response toResponse(Exception e) {
        return Response.status(
                Response.Status.INTERNAL_SERVER_ERROR.getStatusCode()
        ).entity("Une erreur interne s'est produite")
                .build();
    }
}
