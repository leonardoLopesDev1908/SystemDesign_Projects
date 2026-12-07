package com.leonardo.socialmedia.adapters.controllers;

import com.leonardo.socialmedia.adapters.gateways.PostMapper;
import com.leonardo.socialmedia.adapters.gateways.PostRequestDTO;
import com.leonardo.socialmedia.adapters.gateways.PostResponseDTO;
import com.leonardo.socialmedia.application.usecases.GetAllUserPostsUC;
import com.leonardo.socialmedia.application.usecases.GetPostUC;
import com.leonardo.socialmedia.application.usecases.PostUC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/post")
public class PostController {

    private final PostMapper mapper;
    private final PostUC toPostUC;
    private final GetPostUC getPostUC;
    private final GetAllUserPostsUC getAllUserPostsUC;

    public PostController(PostMapper mapper, PostUC toPostUC,
                          GetPostUC getPostUC, GetAllUserPostsUC getAllUserPostsUC) {
        this.mapper = mapper;
        this.toPostUC = toPostUC;
        this.getPostUC = getPostUC;
        this.getAllUserPostsUC = getAllUserPostsUC;
    }

    @PostMapping
    public ResponseEntity<PostResponseDTO> post(@RequestBody PostRequestDTO dto) {
        PostResponseDTO response = mapper.domainToDto(toPostUC.execute(mapper.dtoToDomain(dto)));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{postId}")
    public ResponseEntity<PostResponseDTO> getPost(@PathVariable Long postId){
        PostResponseDTO response = mapper.domainToDto(getPostUC.execute(postId));
        return ResponseEntity.ok(response);
    }

    @GetMapping("/posts/{userId}")
    public ResponseEntity<List<PostResponseDTO>> getAllPosts(@PathVariable Long userId){
        List<PostResponseDTO> response = getAllUserPostsUC.execute(userId).stream()
                .map(mapper::domainToDto)
                .toList();
        return ResponseEntity.ok(response);
    }
}
