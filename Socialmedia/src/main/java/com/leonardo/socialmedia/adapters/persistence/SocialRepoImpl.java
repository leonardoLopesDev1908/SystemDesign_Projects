package com.leonardo.socialmedia.adapters.persistence;

import com.leonardo.socialmedia.adapters.gateways.PostMapper;
import com.leonardo.socialmedia.adapters.gateways.UserMapper;
import com.leonardo.socialmedia.application.gateway.ISocialGateway;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
public class SocialRepoImpl implements ISocialGateway {
    private IPostRepoNeo4j postRepository;
    private IUserRepoNeo4j userRepository;

    private UserMapper userMapper;
    private PostMapper postMapper;

    public SocialRepoImpl(IPostRepoNeo4j postRepository, IUserRepoNeo4j userRepository,
                           UserMapper userMapper, PostMapper postMapper) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.postMapper = postMapper;
    }

    @Override
    public void saveUser(Long userId) {
        System.out.println("user on socialgraphrepo: " + userId);
        UserGraphEntity saved = userRepository.save(new UserGraphEntity(userId));
        System.out.println("SAVED USER ID: " + saved.getId());
    }

    @Override
    public void addFriend(Long friendId, Long userId) {
        UserGraphEntity user = userRepository.findById(userId).orElseThrow(EntityNotFoundException::new);
        UserGraphEntity friend = userRepository.findById(friendId).orElseThrow(EntityNotFoundException::new);

        user.getFriends().add(friend);

        userRepository.save(user);
    }

    @Override
    public void addPost(Long postId, Long userId) {
        UserGraphEntity user = userRepository.findById(userId).orElseThrow(EntityNotFoundException::new);
        PostGraphEntity post = postRepository.findById(postId).orElseThrow(EntityNotFoundException::new);

        user.getPosts().add(post);
        userRepository.save(user);
    }

    @Override
    @Cacheable(value = "neo4j:friends:first", key = "#userId", cacheManager = "neo4jCacheManager")
    public List<Long> getFriendsFirstKind(Long userId) {
        UserGraphEntity user = userRepository.findById(userId).orElseThrow(EntityNotFoundException::new);

        return user.getFriends().stream()
                .map(UserGraphEntity::getId)
                .toList();
    }

    @Override
    @Cacheable(value = "neo4j:friends:second", key = "#userId", cacheManager = "neo4jCacheManager")
    public Set<Long> getFriendsSecondsKind(Long userId) {
        UserGraphEntity user = userRepository.findById(userId).orElseThrow(EntityNotFoundException::new);

        return user.getFriends().stream()
                .map(UserGraphEntity::getFriends)
                .flatMap(Collection::stream)
                .map(UserGraphEntity::getId)
                .filter(id -> !Objects.equals(id, userId))
                .collect(Collectors.toSet());
    }

    @Override
    @Cacheable(value = "neo4j:friends:third", key = "#userId", cacheManager = "neo4jCacheManager")
    public Set<Long> getFriendsThirdPlusKind(Long userId) {
        UserGraphEntity user = userRepository.findById(userId).orElseThrow(EntityNotFoundException::new);

        return user.getFriends().stream()
                .map(UserGraphEntity::getFriends)
                .flatMap(Collection::stream)
                .map(UserGraphEntity::getFriends)
                .flatMap(Collection::stream)
                .map(UserGraphEntity::getId)
                .filter(id -> !Objects.equals(id, userId))
                .collect(Collectors.toSet());
    }
}
