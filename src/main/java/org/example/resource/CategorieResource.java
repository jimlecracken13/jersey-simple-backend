package org.example.resource;

import javax.inject.Inject;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.example.dto.Request.CategorieRequest;
import org.example.model.Categorie;
import org.example.service.CategorieService;

import java.util.stream.Collectors;

@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
//@Secured
public class CategorieResource {
    CategorieService categorieService;
    @Inject
    public CategorieResource(CategorieService categorieService) {
        this.categorieService = categorieService;
    }

    @POST
    public Response addCategorie(Categorie categorie){
        try {
            return Response.status(
                    Response.Status.CREATED
            ).entity(categorieService.addCategorie(categorie).toResponse()).build();
        }catch(RuntimeException e){
            return Response.status(Response.Status.CONFLICT).
                    entity(e.getMessage()).build();
        }

    }

    @GET
    @Path("{libelle}")
    public Response getCategorie(@PathParam("libelle") String libelle){
        Categorie categorie = categorieService.finByLibelle(libelle);
        if(categorie == null){
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Categorie non trouvé")
                    .build();
        }
        return Response.ok(categorie.toResponse()).build();
    }

    @GET
    public Response getAllCategorie(){
        return Response.ok(categorieService.findAll()
                .stream()
                .map(
                        Categorie::toResponse
                )
                .collect(Collectors.toList())).build();
    }

    @DELETE
    @Path("{libelle}")
    public Response deleteAllCategorie(@PathParam("libelle") String  libelle){
        if (categorieService.deleteByLibelle(libelle)){
            return Response.status(
                    Response.Status.NO_CONTENT
            ).build();
        }
        return Response.status(Response.Status.NOT_FOUND)
                .entity("Categorie non trouvé").build();
    }

    @PUT
    @Path("{id}")
    public Response updateCategorie(@PathParam("id") String id, CategorieRequest categorieRequest){
        return Response.status(
                Response.Status.ACCEPTED
        ).entity(categorieService.updateCategorie(categorieRequest, id).toResponse()).build();
    }
}
