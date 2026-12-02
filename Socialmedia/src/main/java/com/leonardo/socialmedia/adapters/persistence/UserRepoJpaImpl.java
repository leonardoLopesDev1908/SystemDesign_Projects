package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.adapters.gateways.UserEntityMapper;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepoJpaImpl implements IUserGateway {

    private final IUserRepoJpa jpaRepository;
    private final IUserRepoNeo4j neo4jRepository;

    private final UserEntityMapper mapper;

    public UserRepoJpaImpl(IUserRepoJpa jpaRepository, UserEntityMapper mapper,
                           IUserRepoNeo4j neo4jRepository) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
        this.neo4jRepository = neo4jRepository;
    }

    @Override
    public User save(User newUser) {
        return mapper.toDomain(jpaRepository.save(mapper.fromDomain(newUser)));
    }

    @Override
    public User getById(Long id) {
        return mapper.toDomain(jpaRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Override
    public User addFriend(Long newFriendId) {
        return null;
    }

    @Override
    public User getUserByPostId(Long id) {
        return null;
    }
}
