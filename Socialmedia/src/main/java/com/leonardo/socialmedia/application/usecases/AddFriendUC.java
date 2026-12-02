package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;

public class AddFriendUC {
    private IUserGateway gateway;

    public AddFriendUC(IUserGateway gateway){
        this.gateway = gateway;
    }

    public User execute(Long id){
        return gateway.addFriend(id);
    }
}
