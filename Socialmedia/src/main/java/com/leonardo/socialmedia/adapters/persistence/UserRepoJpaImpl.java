package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.adapters.gateways.UserMapper;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.application.gateway.MediaContent;
import com.leonardo.socialmedia.domain.models.User;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

@Repository
public class UserRepoJpaImpl implements IUserGateway {

    //private final S3Client s3Client;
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

    @Override
    @Transactional
    public User uploadImage(String username, MediaContent file) {
        if (file.bytes() == null) return null;

        UserJpaEntity user = jpaRepository.findByUsername(username);

        String url = buildKey(user.getId(), file.filename());

        user.setProfilePicUrl(url);
        jpaRepository.save(user);

        return mapper.toDomain(user);
    }

    private String buildKey(Long userId, String filename) {
        if (filename == null) return "";
        String extension = filename.substring(filename.lastIndexOf('.'));

        return "profile-pictures/%d/%s%s".formatted(userId, filename, extension);
    }
}
