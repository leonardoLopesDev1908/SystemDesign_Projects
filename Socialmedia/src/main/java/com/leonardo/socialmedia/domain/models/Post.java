package com.leonardo.socialmedia.domain.models;

import java.time.LocalDateTime;

public class Post {
    private Long id;
    private String title;
    private String body;
    private LocalDateTime timestamp;
    private Long userId;

    public Post(String title, String body, Long userId) {
        this.title = title;
        this.body = body;
        this.userId = userId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getBody() {
        return body;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public Long getUserId() {
        return userId;
    }

    public void setTimestamp(LocalDateTime time) {
        this.timestamp = time;
    }
}
