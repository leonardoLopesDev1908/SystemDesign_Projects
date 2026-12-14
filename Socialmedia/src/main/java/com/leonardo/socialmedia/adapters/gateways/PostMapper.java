package com.leonardo.socialmedia.adapters.gateways;

import com.leonardo.socialmedia.adapters.persistence.PostJpaEntity;
import com.leonardo.socialmedia.domain.models.Post;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class PostMapper {

    public PostJpaEntity fromDomain(Post post) {
        return PostJpaEntity.builder()
                .id(post.getId())
                .title(post.getTitle())
                .body(post.getBody())
                .timestamp(post.getTimestamp())
                .build();
    }

    public Post toDomain(PostJpaEntity entity) {
        Post post = new Post(
                entity.getTitle(),
                entity.getBody(),
                entity.getUserId()
        );
        post.setTimestamp(entity.getTimestamp());
        return post;
    }

    public PostResponseDTO domainToDto(Post post) {

        return new PostResponseDTO(
                post.getTitle(),
                post.getBody(),
                post.getTimestamp().toString()
        );
    }

    public Post dtoToDomain(PostRequestDTO dto) {
        return new Post(dto.title(), dto.body(), dto.userId());
    }
}
