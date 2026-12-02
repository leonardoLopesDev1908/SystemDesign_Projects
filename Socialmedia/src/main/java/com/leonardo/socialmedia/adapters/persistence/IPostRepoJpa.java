package com.leonardo.socialmedia.adapters.persistence;

import org.springframework.data.repository.CrudRepository;

public interface IPostRepoJpa extends CrudRepository<PostJpaEntity, Long> {
}
