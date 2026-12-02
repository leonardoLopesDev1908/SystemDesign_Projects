package com.leonardo.socialmedia.application.gateway;

import com.leonardo.socialmedia.domain.models.User;

public interface IUserGateway {
    User save(User newUser);
    User getById(Long id);
    User addFriend(Long newFriendId);
    User getUserByPostId(Long id);
}
