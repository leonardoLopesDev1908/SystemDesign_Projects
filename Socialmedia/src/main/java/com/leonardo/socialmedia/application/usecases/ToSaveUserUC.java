package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;

public class ToSaveUserUC {
    private IUserGateway gateway;

    public ToSaveUserUC(IUserGateway gateway){
        this.gateway = gateway;
    }

    public User execute(User user){
        return gateway.save(user);
    }
}
