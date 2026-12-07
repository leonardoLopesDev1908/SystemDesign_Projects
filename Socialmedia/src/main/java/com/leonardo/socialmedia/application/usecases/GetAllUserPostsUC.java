package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.domain.models.Post;

import java.util.List;

public class GetAllUserPostsUC {
    private IPostGateway gateway;

    public GetAllUserPostsUC(IPostGateway gateway){
        this.gateway = gateway;
    }

    public List<Post> execute(Long userId){
        return gateway.getAllByUserId(userId);
    }
}
