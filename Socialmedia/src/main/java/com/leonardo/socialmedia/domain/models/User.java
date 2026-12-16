package com.leonardo.socialmedia.domain.models;

import java.util.List;

public class User {

    private Long id;
    private String username;
    private String profilePicUrl;
    private List<Post> posts;
    private List<Long> friends;

    public User(Long id, String username, String profilePicUrl) {
        this.id = id;
        this.username = username;
        this.profilePicUrl = profilePicUrl;
    }

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getProfilePicUrl() { return profilePicUrl; }

    public void setProfilePicUrl(String profilePicUrl) { this.profilePicUrl = profilePicUrl; }
}
