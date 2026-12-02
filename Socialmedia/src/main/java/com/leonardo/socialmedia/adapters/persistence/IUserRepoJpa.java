package com.leonardo.socialmedia.adapters.persistence;

import org.springframework.data.repository.CrudRepository;

public interface IUserRepoJpa extends CrudRepository<UserJpaEntity, Long> {
}
