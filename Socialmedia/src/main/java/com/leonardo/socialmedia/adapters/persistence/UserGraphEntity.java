package com.leonardo.socialmedia.adapters.persistence;


import lombok.Getter;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.util.HashSet;
import java.util.Set;

@Node("User")
@Getter
public class UserGraphEntity {

    @Id
    private Long id;

    public UserGraphEntity() {}

    public UserGraphEntity(Long id){
        this.id = id;
    }

    @Relationship(type = "POSTED", direction =  Relationship.Direction.OUTGOING)
    Set<PostGraphEntity> posts = new HashSet<>();

    @Relationship(type = "FRIEND_OF", direction = Relationship.Direction.OUTGOING)
    Set<UserGraphEntity> friends = new HashSet<>();
}
