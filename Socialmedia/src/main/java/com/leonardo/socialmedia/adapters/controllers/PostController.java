package com.leonardo.socialmedia.adapters.controllers;

import com.leonardo.socialmedia.adapters.gateways.PostMapper;
import com.leonardo.socialmedia.adapters.gateways.PostRequestDTO;
import com.leonardo.socialmedia.adapters.gateways.PostResponseDTO;
import com.leonardo.socialmedia.application.usecases.ToPostUC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/post")
public class PostController {

    private final PostMapper mapper;
    private final ToPostUC toPostUC;

    public PostController(PostMapper mapper, ToPostUC toPostUC) {
        this.mapper = mapper;
        this.toPostUC = toPostUC;
    }

    @PostMapping
    public ResponseEntity<PostResponseDTO> post(@RequestBody PostRequestDTO dto) {
        PostResponseDTO response = mapper.domainToDto(toPostUC.execute(mapper.dtoToDomain(dto)));
        return ResponseEntity.ok(response);
    }
}
