package com.leonardo.socialmedia.adapters.persistence;


import lombok.Getter;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;

@Node("Post")
@Getter
public class PostGraphEntity {

    @Id
    private Long id;

    private PostGraphEntity() {}

    public PostGraphEntity(Long id){
        this.id = id;
    }

    @Relationship(type = "POSTED_BY", direction = Relationship.Direction.OUTGOING)
    UserGraphEntity user;
}