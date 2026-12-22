package com.leonardo.socialmedia.adapters.controllers;

import com.leonardo.socialmedia.adapters.gateways.RequestNewFriendDTO;
import com.leonardo.socialmedia.adapters.gateways.UserMapper;
import com.leonardo.socialmedia.adapters.gateways.UserRequestDTO;
import com.leonardo.socialmedia.adapters.gateways.UserResponseDTO;
import com.leonardo.socialmedia.application.gateway.MediaContent;
import com.leonardo.socialmedia.application.usecases.*;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    private final AddFriendUC addFriendUC;
    private final SaveUserUC toSaveUserUC;
    private final GetFriendsUC getFriendsUC;
    private final UploadImageUC uploadImageUC;
    private final GetUserUC getUserUC;

    private final UserMapper mapper;

    public UserController(SaveUserUC toSaveUserUC, AddFriendUC addFriendUC,
                          GetFriendsUC getFriendsUC, UploadImageUC uploadImageUC, UserMapper mapper,
                          GetUserUC getUserUC) {
        this.toSaveUserUC = toSaveUserUC;
        this.addFriendUC = addFriendUC;
        this.getFriendsUC = getFriendsUC;
        this.uploadImageUC = uploadImageUC;
        this.mapper = mapper;
        this.getUserUC = getUserUC;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponseDTO> getUser(@PathVariable Long id){
        UserResponseDTO response = mapper.domainToDto(getUserUC.execute(id));
        return ResponseEntity.ok(response);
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

    @PostMapping("/me/{username}/profile-pic")
    public ResponseEntity<UserResponseDTO> uploadPicture(
            @RequestBody MultipartFile file,
            @PathVariable("username") String username) throws IOException  {
        UserResponseDTO userResponseDTO = mapper.domainToDto(uploadImageUC.execute(
                username,
                new MediaContent(
                        file.getOriginalFilename(),
                        file.getBytes(),
                        file.getContentType()
                ))
        );

        return ResponseEntity.ok(userResponseDTO);
    }
}
