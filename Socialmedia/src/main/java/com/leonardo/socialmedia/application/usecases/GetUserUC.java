package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.Post;
import com.leonardo.socialmedia.domain.models.User;

public class GetUserUC {
    private IUserGateway gateway;

    public GetUserUC(IUserGateway gateway){
        this.gateway = gateway;
    }

    public User execute(Long id){
        return gateway.getById(id);
    }
}
