package org.example.resource;

import com.google.gson.Gson;
import org.example.dto.Request.ProduitRequest;
import org.example.dto.Response.ResponseCategorie;
import org.example.dto.Response.ResponseProduit;
import org.example.model.Categorie;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.ws.rs.client.Client;
import javax.ws.rs.client.ClientBuilder;
import javax.ws.rs.client.Entity;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

public class ProduitResourceTest {

    private final String baseUrl = "http://localhost:8080/jersey-simple-app/webapi/";
    private final Gson gson = new Gson();
    String codeBar = "codeBar" + System.currentTimeMillis();


    @BeforeEach
    /**
     * creer un produit
     */
    public void setup() {
        // on créer d'abord une categorie
        Categorie categorie = new Categorie();
        categorie.setLibelle("libelle" + System.currentTimeMillis());
        System.out.println(categorie.getLibelle());
        //convertion en json
        String json =  gson.toJson(categorie);

        //ajouter la categorie
        Client client =  ClientBuilder.newClient();
        Response response = client
                .target(baseUrl + "categories")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(json, MediaType.APPLICATION_JSON));

        Assertions.assertEquals(Response.Status.CREATED.getStatusCode(), response.getStatus());

        //on recupère la categorie ajoutée
        ResponseCategorie responseCategorie = gson
                .fromJson(response.readEntity(String.class), ResponseCategorie.class);
        System.out.println(codeBar);
        //on creer le produit
        ProduitRequest produitRequest = new ProduitRequest();
        produitRequest.setLibelle("produit" + System.currentTimeMillis());
        produitRequest.setQuantite(50);
        produitRequest.setCodeBar(codeBar);
        produitRequest.setPrixVente(500.0);
        produitRequest.setPrixAchat(400.0);
        produitRequest.setIdCategorie(responseCategorie.getId());

        //convertion en json
        String jsonProduit =  gson.toJson(produitRequest);

        //ajouter le produit dans la base de données
        Response response1 = client.target(baseUrl + "produits")
                .request(MediaType.APPLICATION_JSON)
                .post(Entity.entity(produitRequest, MediaType.APPLICATION_JSON));

        //verifier si insérer
        Assertions.assertEquals(Response.Status.CREATED.getStatusCode(), response1.getStatus());

        ResponseProduit responseProduit =  gson.fromJson(response1.readEntity(String.class), ResponseProduit.class);
        Assertions.assertNotNull(responseProduit.getId());
    }


    @Test
    void doitRetourneTousLesproduits(){
        Client client = ClientBuilder.newClient();
        Response response = client.target(baseUrl + "produits")
                .request(MediaType.APPLICATION_JSON)
                .get();

        Assertions.assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        String entity = response.readEntity(String.class);
        Assertions.assertNotNull(entity);
        client.close();
    }

    @Test //mettre à jour un produit
    void doitMettreAJourUnProduit() {
        Client client = ClientBuilder.newClient();
        System.out.println("code Bar: " + codeBar);
        Response response = client.target(baseUrl + "produits/" + codeBar)
                .request(MediaType.APPLICATION_JSON)
                .get();
        //recuperer le produit par son code bar en premier
        Assertions.assertEquals(Response.Status.OK.getStatusCode(), response.getStatus());
        ResponseProduit responseProduit =  gson
                .fromJson(response.readEntity(String.class), ResponseProduit.class);
        //recuper son id
        String id = responseProduit.getId();

        //modifier les champs
        String libelle = "produit" + System.currentTimeMillis();
        int quantite = 100;
        double prixAchat = 350.0;
        ProduitRequest produitRequest = new ProduitRequest();
        produitRequest.setLibelle(libelle);
        produitRequest.setQuantite(quantite);
        produitRequest.setPrixAchat(prixAchat);

        String json = gson.toJson(produitRequest);
        Response reponse1 = client.target(baseUrl + "produits/" + id)
                .request(MediaType.APPLICATION_JSON)
                .put(Entity.entity(json, MediaType.APPLICATION_JSON));
        Assertions.assertEquals(Response.Status.OK.getStatusCode(), reponse1.getStatus());
        System.out.println("code Bar: " + codeBar);
        //recuperer le produit modifier
        Response response2 = client.target(baseUrl + "produits/" + codeBar)
                .request(MediaType.APPLICATION_JSON)
                .get();
        Assertions.assertEquals(Response.Status.OK.getStatusCode(), response2.getStatus());

        //comparer les champs modifiés
        ResponseProduit responseProduit1 =  gson
                .fromJson(response2.readEntity(String.class), ResponseProduit.class);

        Assertions.assertTrue(
                ((responseProduit1.getQuantite() == quantite)
                &&
                        (responseProduit1.getPrixAchat() == prixAchat)
                &&
                        responseProduit1.getLibelle().equals(libelle))
        );
    }
/*
    @Test
    void doitSupprimerUnProduit() {
        Client client = ClientBuilder.newClient();
        Response response = client.target(baseUrl + "produits/" + "code/" + codeBar)
                .request(MediaType.APPLICATION_JSON)
                .delete();
        System.out.println(codeBar);
        System.out.println(response.readEntity(String.class));
        Assertions.assertEquals(Response.Status.NO_CONTENT.getStatusCode(), response.getStatus());
        client.close();
    }*/
}
