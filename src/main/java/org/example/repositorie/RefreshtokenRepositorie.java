package org.example.repositorie;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.result.DeleteResult;
import org.bson.Document;
import org.bson.types.ObjectId;
import org.example.db.MongodbManager;

import javax.inject.Inject;
import javax.inject.Singleton;
import java.util.ArrayList;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;


@Singleton
public class RefreshtokenRepositorie {
    MongoCollection<Document> refreshCollection;
    private final MongodbManager mongodbManager;
    @Inject
    public RefreshtokenRepositorie(MongodbManager mongodbManager) {
        this.mongodbManager = mongodbManager;
        MongoDatabase mongoDatabase = mongodbManager.getDatabase();
        this.refreshCollection = mongoDatabase.getCollection("refresh");
    }

    public Document getRefreshToken(String userId){
        return refreshCollection
                .find(
                eq("userId", userId)
                )
        .first();
    }

    public List<Document> getRefreshTokens(){
        return refreshCollection.find()
                .into(new ArrayList<Document>());
    }

    public DeleteResult deleteRefresh(ObjectId id){
        return  refreshCollection.deleteOne(eq("_id", id));
    }
}
