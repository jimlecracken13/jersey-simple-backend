package org.example.service;

import java.lang.module.FindException;
import java.util.List;

import org.example.dto.Request.ProduitRequest;
import org.example.model.Produit;
import org.example.repositorie.CategorieRepositorie;
import org.example.repositorie.ProduitRepositorie;
import org.example.utilities.MapperTo;

import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.UpdateResult;

import javassist.NotFoundException;

import javax.inject.Inject;
import javax.inject.Singleton;

@Singleton
public class ProduitService {
    private final ProduitRepositorie repo;

    //injecter le repo
    @Inject
    public ProduitService( ProduitRepositorie repo) {
        this.repo = repo;
    }

    //ajouter un produit
    public Produit addProduit(ProduitRequest produit) throws NotFoundException, FindException {
       return repo.addProduit(produit);
    }

    //recupérer tous un produite
    public Produit getByCodeBar(String codeBar){
        return repo.findByCodeBar(codeBar);
    }

    //recuperer tous les produits
    public List<Produit> getAll(){
        return repo.findAll();
    }

    //supprimer un produits
    public boolean deleteByCodeBar(String codeBar){
        DeleteResult deleteResult = repo.deleteByCodeBar(codeBar);
        return deleteResult.getDeletedCount() == 1;
    }

    //supprimer by id
    public boolean deleteById(String id){
        DeleteResult deleteResult = repo.deleteById(id);
        return deleteResult.getDeletedCount() > 0;
    }

    //mettre à jour un produit
    public UpdateResult updateProduit(ProduitRequest produit, String id){
     return repo.updateResult(produit, id);
    }

    //produit by categorie
    public List<Produit> getByCategorie(String idCategorie){
        return  repo.getProduitByCategorie(idCategorie);
    }

}
