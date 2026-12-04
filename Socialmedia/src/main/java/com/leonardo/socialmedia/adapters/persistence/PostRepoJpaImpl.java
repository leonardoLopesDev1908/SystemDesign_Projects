package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.adapters.gateways.PostEntityMapper;
import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.domain.models.Post;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PostRepoJpaImpl implements IPostGateway {

    private final IPostRepoJpa repository;
    private final PostEntityMapper mapper;

    public PostRepoJpaImpl(IPostRepoJpa repository, PostEntityMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public Post post(Post postToSave) {
        PostJpaEntity savedPost = repository.save(mapper.fromDomain(postToSave));
        return mapper.toDomain(savedPost);
    }

    @Override
    public Post getById(Long id) {
        return mapper.toDomain(repository.findById(id).orElseThrow(EntityNotFoundException::new));
    }

    @Override
    public List<Post> getAllByUserId(Long id) {
        List<PostJpaEntity> posts = repository.findAllByUserId(id);
        return posts.stream()
                .map(mapper::toDomain)
                .toList();
    }
}
