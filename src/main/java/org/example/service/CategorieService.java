package org.example.service;

import org.example.dto.Request.CategorieRequest;
import org.example.model.Categorie;
import org.example.repositorie.CategorieRepositorie;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.util.List;

@Singleton
public class CategorieService {
    private final CategorieRepositorie categorieRepositorie;
    @Inject
    public CategorieService(CategorieRepositorie categorieRepositorie){
        this.categorieRepositorie = categorieRepositorie;
    }
    //ajouter une categorie
    public Categorie addCategorie(Categorie categorie){
        return categorieRepositorie.addCategorie(categorie);
    }

    //modifier une categorie
    public Categorie updateCategorie(CategorieRequest categorieRequest, String id){
        return categorieRepositorie.getUpdate(categorieRequest, id);
    }

    //tous les categorie
    public List<Categorie> findAll(){
        return categorieRepositorie.getCategorie();
    }

    //une categorie
    public Categorie finByLibelle(String libelle){
        return categorieRepositorie.getCategorieByLibelle(libelle);
    }

    //supprimer une categorie
    public boolean deleteByLibelle(String libelle){
        return categorieRepositorie.deleteCategorieByLibelle(libelle).getDeletedCount()>0;
    }
}
