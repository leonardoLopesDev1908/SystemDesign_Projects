package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.domain.models.Post;

public class ToPostUC {
    private IPostGateway gateway;

    public ToPostUC(IPostGateway gateway){
        this.gateway = gateway;
    }

    public Post execute(Post post) {
        return gateway.post(post);
    }
}
