package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.ISocialGateway;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;

public class AddFriendUC {
    private ISocialGateway gateway;

    public AddFriendUC(ISocialGateway gateway){
        this.gateway = gateway;
    }

    public void execute(Long friendId, Long userId){
        gateway.addFriend(friendId, userId);
    }
}
