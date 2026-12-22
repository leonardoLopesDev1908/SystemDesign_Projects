package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.application.gateway.ISocialGateway;
import com.leonardo.socialmedia.domain.models.Post;

import java.time.LocalDateTime;

public class PostUC {
    private IPostGateway gateway;
    private ISocialGateway socialGateway;

    public PostUC(IPostGateway gateway, ISocialGateway socialGateway){
        this.gateway = gateway;
        this.socialGateway = socialGateway;
    }

    public Post execute(Post post) {
        Post savedPost = gateway.post(post);
//        if(savedPost != null) {
//            socialGateway.addPost(savedPost.getId(), post.getUserId());
//        }
        return savedPost;
    }
}
