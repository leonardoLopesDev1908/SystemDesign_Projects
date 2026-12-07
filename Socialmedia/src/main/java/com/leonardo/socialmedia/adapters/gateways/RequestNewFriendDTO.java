package com.leonardo.socialmedia.adapters.gateways;

public record RequestNewFriendDTO(
        Long userId,
        Long friendId
) {}
