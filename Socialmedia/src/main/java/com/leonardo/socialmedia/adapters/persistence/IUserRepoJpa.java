package com.leonardo.socialmedia.adapters.persistence;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IUserRepoJpa extends CrudRepository<UserJpaEntity, Long> {
    UserJpaEntity findByUsername(String username);
}
