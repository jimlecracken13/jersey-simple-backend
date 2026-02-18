package org.example.repositorie;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.combine;
import static com.mongodb.client.model.Updates.set;

import java.lang.module.FindException;
import java.util.ArrayList;
import java.util.List;

import org.bson.BsonValue;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.example.db.MongodbManager;
import org.example.dto.Request.ProduitRequest;
import org.example.model.Categorie;
import org.example.model.Produit;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;

import javassist.NotFoundException;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ProduitRepositorie {
    MongoCollection<Produit> collection;
    private final CategorieRepositorie categorieRepositorie;
    MongodbManager mongoManager;
    @Inject
    public ProduitRepositorie(CategorieRepositorie categorieRepositorie,  MongodbManager mongoManager) {
    	this.mongoManager = mongoManager;
        MongoDatabase mongoDatabase = mongoManager.getDatabase();
        this.collection = mongoDatabase.getCollection("produits", Produit.class);
        this.categorieRepositorie = categorieRepositorie;
    }

    //ajouter un produit
    public Produit addProduit(ProduitRequest requestProduit) throws NotFoundException {
        //verifie si categorie existe
        Categorie categorie = categorieRepositorie.getCategorieById(requestProduit.getIdCategorie());
        if (categorie == null) {
            throw new NotFoundException("Categorie non existant");
        }
        //verifier si produit déjà present?
        Produit existant = findByCodeBar(requestProduit.getCodeBar());
        if (existant != null) {
            throw new FindException("Produit existant");
        }
        //creer l'objet produit
        Produit produit = new Produit().toProduit(requestProduit);
        produit.setCategorie(categorie);
        //ajouter produit avec categorie
        InsertOneResult result =  collection.insertOne(produit);

        if (!result.wasAcknowledged() || result.getInsertedId() == null) {
           return null;
        }
        BsonValue insertedId = result.getInsertedId();
        // Utiliser l'id de l'insertion pour retrouver l'element et le retourner
        Bson filter = Filters.eq("_id", insertedId);
        return collection.find(filter).first();
    }

    //get all produits
    public List<Produit> findAll(){

        return collection.find().into(new ArrayList<>());
    }

    //get a produit by codeBar
    public Produit findByCodeBar(String codeBar){
        return collection.find(
                eq("codeBar", codeBar)
        ).first();
    }

    public Produit findById(String id){
        return collection.find(eq("_id",new ObjectId(id))).first();
    }

    //modifier un produit
    public UpdateResult updateResult(ProduitRequest request, String id){
        Categorie categorie;
        //verifier si categorie id present
        if(request.getIdCategorie()!=null){
            categorie = categorieRepositorie.getCategorieById(request.getIdCategorie());
            if(categorie == null){
                throw new RuntimeException("Categorie introuvable");
            }
        }

        //recuperer l'existant
        Produit produit = findById(id);

        if (produit == null){
            throw new javax.ws.rs.NotFoundException("Produit introuvable");
        }

        return collection.updateOne(
                eq("_id", new ObjectId(id)),
                combine(
                        set("libelle", request.getLibelle() == null ?
                                produit.getLibelle() : request.getLibelle()),
                        set("prixVente", request.getPrixVente() == null ?
                                produit.getPrixVente() : request.getPrixVente()),
                        set("prixAchat", request.getPrixAchat() == null ?
                                produit.getPrixAchat() : request.getPrixAchat()),
                        set("quantite", request.getQuantite() == null ?
                                produit.getQuantite() : request.getQuantite()),
                        set("codeBar", request.getCodeBar() == null ?
                                produit.getCodeBar() : request.getCodeBar()),
                        set("categorie", request.getIdCategorie() == null ?
                                produit.getCategorie():
                                categorieRepositorie.getCategorieById(request.getIdCategorie()))
                )
        );
    }
    //delete a produit by codeBar
    public DeleteResult deleteByCodeBar(String codeBar){
        return collection.deleteOne(
                eq("codeBar", codeBar)
        );
    }

    public DeleteResult deleteById(String id){
        return collection.deleteOne(eq("_id",new ObjectId(id)));
    }

    //produit by categorie
    public List<Produit> getProduitByCategorie(String idCategorie){
        return collection.find(
                eq("categorie._id",new ObjectId(idCategorie))
        ).into(new ArrayList<>());
    }

}
