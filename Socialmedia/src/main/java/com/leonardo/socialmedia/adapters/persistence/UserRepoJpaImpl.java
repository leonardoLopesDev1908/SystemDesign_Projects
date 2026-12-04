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

    private final UserEntityMapper mapper;

    public UserRepoJpaImpl(IUserRepoJpa jpaRepository, UserEntityMapper mapper,
                           IUserRepoNeo4j neo4jRepository) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public User save(User newUser) {
        return mapper.toDomain(jpaRepository.save(mapper.fromDomain(newUser)));
    }

    @Override
    public User getById(Long id) {
        return mapper.toDomain(jpaRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }
}
