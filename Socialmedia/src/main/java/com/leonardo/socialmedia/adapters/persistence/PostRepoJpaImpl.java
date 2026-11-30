package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import org.springframework.stereotype.Repository;

@Repository
public class PostRepoJpaImpl implements IPostGateway {

    private final IPostRepoJpa repository;

    public PostRepoJpaImpl(IPostRepoJpa repository) {
        this.repository = repository;
    }
}
