package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.domain.models.Post;

public class PostUC {
    private IPostGateway gateway;

    public PostUC(IPostGateway gateway){
        this.gateway = gateway;
    }

    public Post execute(Post post) {
        return gateway.post(post);
    }
}
