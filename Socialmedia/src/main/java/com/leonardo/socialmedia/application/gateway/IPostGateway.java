package com.leonardo.socialmedia.application.gateway;

import com.leonardo.socialmedia.adapters.gateways.PostRequestDTO;
import com.leonardo.socialmedia.adapters.gateways.PostResponseDTO;
import com.leonardo.socialmedia.domain.models.Post;

import java.util.List;

public interface IPostGateway {
    Post post(Post postToSave);
    Post getById(Long id);
    List<Post> getAllByUserId(Long id);
}
