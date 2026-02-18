package org.example.resource;


import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Context;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.SecurityContext;

import org.bson.types.ObjectId;
import org.example.binding.Secured;
import org.example.dto.Request.RequestUser;
import org.example.model.UserModel;
import org.example.service.UserService;

@Path("/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Secured
public class UserResource {
    /**
     * simple crud
     */
    @Context
    SecurityContext securityContext;
    //injection de dépendance
    private final UserService service;
    @Inject
    public UserResource(UserService service) {
        this.service = service;
    }

    @GET
    @Path("/{id}")
    public Response getUserById(@PathParam("id") String id){
        //convertir string en objectId
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Id invalide")
                    .build();
        }

        UserModel user = service.getUserById(objectId);
        if(user == null){
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Utilisateur non trouvé")
                    .build();
        }
        return Response.ok(user.toResponse()).build();
    }

    @GET
    @Path("/email/{email}")//modifier en record, body ou query param
    public Response getUserByEmail(@PathParam("email") String email){
        return Response.ok(service.getUserByEmail(email)).build();
    }
    
    @GET
    public Response getAllUsers(){
        
        return Response.ok(service.getAllUsers()
                .stream()
                .map(
                        UserModel::toResponse
                ).collect(Collectors.toList())
        ).build();
    }

    @PUT
    @Path("/{id}")
    public Response updateUser(RequestUser user, @PathParam("id") String id){
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Id invalide")
                    .build();
        }

        RequestUser update = service.updateUser(objectId, user);
        if (update == null) {
            return Response.status(
                    Response.Status.NOT_FOUND
            ).entity("Utilisateur avec l'id" + id + " n'existe pas").build();
        }

        return Response.ok(update).build();
    }

    @DELETE
    @Path("/{id}")
    public Response deleteUser(@PathParam("id") String id){
        ObjectId objectId;
        try {
            objectId = new ObjectId(id);
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Id invalide")
                    .build();
        }
        boolean deleted = service.deleteUser(objectId);
        if(deleted){
            return Response.noContent().build();
        }
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Utilisateur n'existe pas")
                    .build();

    }
}
