package com.leonardo.socialmedia.adapters.persistence;

import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IUserRepoNeo4j extends Neo4jRepository<UserGraphEntity, Long> {
}
