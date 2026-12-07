package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.domain.models.Post;
import com.leonardo.socialmedia.domain.models.User;

public class GetPostUC {
    private IPostGateway gateway;

    public GetPostUC(IPostGateway gateway){
        this.gateway = gateway;
    }

    public Post execute(Long id){
        return gateway.getById(id);
    }
}
