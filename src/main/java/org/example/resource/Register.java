package org.example.resource;

import javax.inject.Inject;
import javax.validation.Valid;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.example.model.UserModel;
import org.example.service.UserService;

@Path("/register")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class Register {
    private final UserService service;
	@Inject
     public Register(UserService service){
        this.service = service;
    }

    @POST
    public Response createUser(@Valid UserModel user){
        UserModel created = service.addUser(user);

        if (created == null) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Email déjà utilisé")
                    .build();
        }

        return Response.status(Response.Status.CREATED)
                .entity(created)
                .build();
    }
}
