package com.leonardo.socialmedia.adapters.controllers;

import com.leonardo.socialmedia.adapters.gateways.RequestNewFriendDTO;
import com.leonardo.socialmedia.adapters.gateways.UserMapper;
import com.leonardo.socialmedia.adapters.gateways.UserRequestDTO;
import com.leonardo.socialmedia.adapters.gateways.UserResponseDTO;
import com.leonardo.socialmedia.application.usecases.AddFriendUC;
import com.leonardo.socialmedia.application.usecases.GetFriendsUC;
import com.leonardo.socialmedia.application.usecases.SaveUserUC;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final AddFriendUC addFriendUC;
    private final SaveUserUC toSaveUserUC;
    private final GetFriendsUC getFriendsUC;

    private final UserMapper mapper;

    public UserController(SaveUserUC toSaveUserUC, AddFriendUC addFriendUC,
                          GetFriendsUC getFriendsUC, UserMapper mapper) {
        this.toSaveUserUC = toSaveUserUC;
        this.addFriendUC = addFriendUC;
        this.getFriendsUC = getFriendsUC;
        this.mapper = mapper;
    }

    @PostMapping
    public ResponseEntity<UserResponseDTO> saveUser(@RequestBody UserRequestDTO dto) {
        UserResponseDTO response = mapper.domainToDto(toSaveUserUC.execute(mapper.dtoToDomain(dto)));
        return ResponseEntity.ok(response);
    }

    @PostMapping("/friends/add-friend")
    public ResponseEntity<Void> addFriend(@RequestBody RequestNewFriendDTO dto) {
        addFriendUC.execute(dto.friendId(), dto.userId());
        return ResponseEntity.status(HttpStatus.OK).build();
    }

    @GetMapping("/friends/{userId}")
    public ResponseEntity<List<UserResponseDTO>> getFriends(@PathVariable Long userId) {
        List<UserResponseDTO> response = getFriendsUC.execute(userId).stream()
                .map(mapper::domainToDto)
                .toList();
        return ResponseEntity.ok(response);
    }
}
