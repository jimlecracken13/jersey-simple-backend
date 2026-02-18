package org.example.repositorie;

import static com.mongodb.client.model.Filters.eq;
import static com.mongodb.client.model.Updates.combine;
import static com.mongodb.client.model.Updates.set;

import java.util.ArrayList;
import java.util.List;

import org.bson.BsonValue;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;
import org.example.db.MongodbManager;
import org.example.dto.Request.CategorieRequest;
import org.example.model.Categorie;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import com.mongodb.client.result.InsertOneResult;
import com.mongodb.client.result.UpdateResult;

import javax.inject.Inject;

public class CategorieRepositorie {
    MongoCollection<Categorie> collection;
    //data base accès
    private final MongodbManager mongodbManager;
    @Inject
    public CategorieRepositorie(MongodbManager mongodbManager) {
        this.mongodbManager = mongodbManager;
        MongoDatabase mongoDatabase = mongodbManager.getDatabase();
        this.collection = mongoDatabase.getCollection("categories", Categorie.class);
    }

    //ajouter une categorie
    public Categorie addCategorie(Categorie categorie){
        //verifier qu'une categorie avec le même libéllé n'existe pas déjà
        if(getCategorieByLibelle(categorie.getLibelle()) != null){
            throw new RuntimeException("Categorie déjà existant");
        }
        InsertOneResult result = collection.insertOne(categorie);
        BsonValue insertId = result.getInsertedId();
        if (insertId != null) {
            categorie.setId(insertId.asObjectId().getValue());
        }
        //recuperer la categorie ajoutée
        Bson filter = eq("libelle", categorie.getLibelle());

        return collection.find(filter).first();
    }

    //toutes categories
    public List<Categorie> getCategorie(){
        return collection.find().into(
                new ArrayList<Categorie>()
        );
    }
    //trouvé catégorie par son libellé
    public Categorie getCategorieByLibelle(String libelle){
        return collection.find(
                eq("libelle", libelle)
        ).first();
    }

    //mettre à jour une categorie
    public Categorie getUpdate(CategorieRequest categorieRequest, String id){
        //rechercher la categorie
        Categorie categorieExistant = getCategorieById(id);
        //verifier que la categorie existe
        if(categorieExistant == null){
            return null;
        }
        UpdateResult result = collection.updateOne(
          eq("_id", new ObjectId(id)),
          combine(
                  set("libelle",
                          categorieRequest.getLibelle() == null ?
                                  categorieExistant.getLibelle() : categorieRequest.getLibelle())
          )
        );
        if(result.getMatchedCount() == 0){
            return null;
        }
        return getCategorieById(id);
    }

    //delete by libelle
    public DeleteResult  deleteCategorieByLibelle(String libelle){
        return collection.deleteOne(eq("libelle", libelle));
    }

    //delete by id
    public DeleteResult deleteCategorieByCategorie(String id){
        return collection.deleteOne(eq("_id", new ObjectId(id)));
    }

    //categorie
    public Categorie getCategorieById(String id){
        return collection.find(eq("_id", new ObjectId(id))).first();
    }
}
