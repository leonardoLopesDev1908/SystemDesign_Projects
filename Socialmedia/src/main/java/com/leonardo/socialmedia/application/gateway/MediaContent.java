package com.leonardo.socialmedia.application.gateway;

public record MediaContent(
        String filename,
        byte[] bytes,
        String contentType
) {}
