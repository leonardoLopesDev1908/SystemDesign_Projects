package com.leonardo.socialmedia.adapters.controllers;

import com.leonardo.socialmedia.adapters.gateways.UserMapper;
import com.leonardo.socialmedia.adapters.gateways.UserRequestDTO;
import com.leonardo.socialmedia.adapters.gateways.UserResponseDTO;
import com.leonardo.socialmedia.application.usecases.AddFriendUC;
import com.leonardo.socialmedia.application.usecases.ToSaveUserUC;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {

    private final ToSaveUserUC toSaveUserUC;
    private final AddFriendUC addFriendUC;

    private final UserMapper mapper;

    public UserController(ToSaveUserUC toSaveUserUC, AddFriendUC addFriendUC,
                          UserMapper mapper) {
        this.toSaveUserUC = toSaveUserUC;
        this.addFriendUC = addFriendUC;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> saveUser(@RequestBody UserRequestDTO dto) {
        UserResponseDTO response = mapper.domainToDto(toSaveUserUC.execute(mapper.dtoToDomain(dto)));
        return ResponseEntity.ok(response);
    }

}
