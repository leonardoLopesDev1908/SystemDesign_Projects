package com.leonardo.socialmedia.domain.models;

import java.util.List;

public class User {

    private Long id;
    private String username;
    private List<Post> posts;
    private List<Long> friends;

    public User(Long id, String username, List<Post> posts, List<Long> friends) {
        this.id = id;
        this.username = username;
        this.posts = posts;
        this.friends = friends;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public List<Post> getPosts() {
        return posts;
    }

    public List<Long> getFriends() {
        return friends;
    }
}
