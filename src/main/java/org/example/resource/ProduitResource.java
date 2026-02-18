package org.example.resource;

import java.lang.module.FindException;
import java.util.List;
import java.util.stream.Collectors;

import javax.inject.Inject;
import javax.ws.rs.Consumes;
import javax.ws.rs.DELETE;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.PUT;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

import org.example.dto.Request.ProduitRequest;
import org.example.model.Produit;
import org.example.service.ProduitService;

import javassist.NotFoundException;

@Path("/produits")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
//@Secured
public class ProduitResource {

    private final ProduitService produitService;
    @Inject
    public ProduitResource(ProduitService produitService) {
        this.produitService =  produitService;
    }

    //ajouter une categorie
    @POST
    public Response addProduits(ProduitRequest produit){
        try{
            return Response
                    .status(Response.Status.CREATED)
                    .entity(produitService.addProduit(produit).toResponse()).build();
        }
        catch (NotFoundException e) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity(e.getMessage()).build();
        }
        catch(FindException e) {
            return Response.status(
                    Response.Status.CONFLICT
            ).entity(e.getMessage()).build();
        }
    }

    @GET
    @Path("{codeBar}")
    public Response getProduitByCodeBar(@PathParam("codeBar") String codeBar){
        Produit produit = produitService.getByCodeBar(codeBar);
        if(produit == null){
            return Response.status(Response.Status.NOT_FOUND).
                    entity("Produit non trouvé")
                    .build();
        }
        return  Response.ok(produit.toResponse()).build();
    }
    //tous les produits
    @GET
    public Response getAllProduits(){
        List<Produit> produits = produitService.getAll();
        return Response.ok(produits.stream().map(
                Produit::toResponse
        ).collect(Collectors.toList())
        ).build();
    }

    //mise à jour d'un produit
    @PUT
    @Path("/{id}")
    public Response updateProduit(ProduitRequest produit, @PathParam("id") String id){
        produitService.updateProduit(produit,id);
        return Response.ok().build();
    }


    @DELETE
    @Path("code/{codeBar}")
    public Response deleteProduitByCodeBar(@PathParam("codeBar") String codeBar){
        boolean produitDel = produitService.deleteByCodeBar(codeBar);
        if (produitDel){
           Response.noContent().build();
        }
        return Response.status(Response.Status.NOT_FOUND).
        entity("Produit non trouvé").build();
    }

    @DELETE
    @Path("id/{id}")
    public Response deleteProduitById(@PathParam("id") String id){
        boolean produitDel = produitService.deleteById(id);
        if(produitDel){
            return Response.status(
                    Response.Status.NO_CONTENT
            ).build();
        }
        return  Response.status(Response.Status.NOT_FOUND).
                entity("Produit non trouvé").
        build();
    }

    @GET
    @Path("/categorie/{id}")
    public Response getProduitByCategorie(@PathParam("id") String idCategorie){
        List<Produit> produits = produitService.getByCategorie(idCategorie);
        return Response.ok(produits.stream().map(
                Produit::toResponse
                ).collect(Collectors.toList())
        ).build();
    }

}
