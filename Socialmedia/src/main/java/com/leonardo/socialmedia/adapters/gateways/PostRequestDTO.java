package com.leonardo.socialmedia.adapters.gateways;

public record PostRequestDTO(
        String title,
        String body,
        Long userId
) {}
