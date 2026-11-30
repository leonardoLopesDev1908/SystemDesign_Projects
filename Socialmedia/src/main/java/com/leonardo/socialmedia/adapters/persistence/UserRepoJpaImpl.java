package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.application.gateway.IUserGateway;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepoJpaImpl implements IUserGateway {

    private final IUserRepoJpa repository;

    public UserRepoJpaImpl(IUserRepoJpa repository) {
        this.repository = repository;
    }
}
