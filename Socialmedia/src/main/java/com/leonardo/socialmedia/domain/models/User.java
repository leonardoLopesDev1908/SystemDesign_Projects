package com.leonardo.socialmedia.domain.models;

import java.util.List;

public class User {

    private Long id;
    private String username;
    private List<Post> posts;
    private List<Long> friends;

    public User(Long id, String username) {
        this.id = id;
        this.username = username;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }
}
