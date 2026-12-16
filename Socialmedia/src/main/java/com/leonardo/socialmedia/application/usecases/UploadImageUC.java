package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.application.gateway.MediaContent;
import com.leonardo.socialmedia.domain.models.User;

public class UploadImageUC {
    private final IUserGateway gateway;

    public UploadImageUC(IUserGateway gateway) {
        this.gateway = gateway;
    }

    public User execute(String username, MediaContent media){
        return this.gateway.uploadImage(username, media);
    }
}
