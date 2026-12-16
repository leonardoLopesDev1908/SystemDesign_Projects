package com.leonardo.socialmedia.adapters.gateways;

import com.leonardo.socialmedia.adapters.persistence.UserJpaEntity;
import com.leonardo.socialmedia.domain.models.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserJpaEntity fromDomain(User user) {
        return UserJpaEntity.builder()
                .id(user.getId())
                .username(user.getUsername())
                .build();
    }

    public User toDomain(UserJpaEntity entity){
        return new User(
                entity.getId(),
                entity.getUsername(),
                entity.getProfilePicUrl()
        );
    }

    public User dtoToDomain(UserRequestDTO dto) {
        return new User(
                null,
                dto.username(),
                null
        );
    }

    public UserResponseDTO domainToDto(User user) {
        return new UserResponseDTO(
                user.getUsername(),
                user.getProfilePicUrl()
        );
    }
}
