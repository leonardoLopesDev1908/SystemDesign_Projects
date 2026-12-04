package com.leonardo.socialmedia.adapters.persistence;

import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IPostRepoJpa extends CrudRepository<PostJpaEntity, Long> {
    List<PostJpaEntity> findAll();
    List<PostJpaEntity> findAllByUserId(Long userId);
}
