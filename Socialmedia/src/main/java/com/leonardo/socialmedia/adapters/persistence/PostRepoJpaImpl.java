package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.adapters.gateways.PostMapper;
import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.domain.models.Post;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public class PostRepoJpaImpl implements IPostGateway {

    private final IPostRepoJpa repository;
    private final PostMapper mapper;

    public PostRepoJpaImpl(IPostRepoJpa repository, PostMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Post post(Post postToSave) {
        postToSave.setTimestamp(LocalDateTime.now());
        PostJpaEntity savedPost = repository.save(mapper.fromDomain(postToSave));
        return mapper.toDomain(savedPost);
    }

    @Override
    @Cacheable(value = "psql:post:first", key = "#postId", cacheManager = "psqlCacheManager")
    public Post getById(Long id) {
        return mapper.toDomain(repository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Override
    @Cacheable(value = "psql:post:second", key = "#userId", cacheManager = "psqlCacheManager")
    public List<Post> getAllByUserId(Long id) {
        List<PostJpaEntity> posts = repository.findAllByUserId(id);
        return posts.stream()
                .map(mapper::toDomain)
                .toList();
    }
}
