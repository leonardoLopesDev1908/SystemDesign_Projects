package com.leonardo.socialmedia.application.gateway;

import com.leonardo.socialmedia.domain.models.Post;
import com.leonardo.socialmedia.domain.models.User;

import java.util.List;
import java.util.Set;

public interface ISocialGateway {
    void saveUser(Long userId);
    void addFriend(Long friendId, Long userId);
    void addPost(Long postId, Long userId);
    List<Long> getFriendsFirstKind(Long userId);
    Set<Long> getFriendsSecondsKind(Long userId);
    Set<Long> getFriendsThirdPlusKind(Long userId);
}
