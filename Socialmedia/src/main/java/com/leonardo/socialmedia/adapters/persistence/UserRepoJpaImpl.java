package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.adapters.gateways.UserMapper;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepoJpaImpl implements IUserGateway {

    private final IUserRepoJpa jpaRepository;

    private final UserMapper mapper;

    public UserRepoJpaImpl(IUserRepoJpa jpaRepository, UserMapper mapper,
                           IUserRepoNeo4j neo4jRepository) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public User save(User newUser) {
        return mapper.toDomain(jpaRepository.save(mapper.fromDomain(newUser)));
    }

    @Override
    @Cacheable(value = "psql:user:first", key = "#userId", cacheManager = "psqlCacheManager")
    public User getById(Long id) {
        return mapper.toDomain(jpaRepository.findById(id).orElseThrow(EntityNotFoundException::new));
    }
}
