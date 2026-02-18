package org.example.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

import java.time.Instant;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RefreshTokenModel {
    @BsonId
    @BsonProperty("_id")
    private ObjectId id;
    private String value;
    private String userId;
    private Instant expiresAt;
}
