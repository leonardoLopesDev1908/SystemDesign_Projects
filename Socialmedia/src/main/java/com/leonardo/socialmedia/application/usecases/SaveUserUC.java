package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.ISocialGateway;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;

public class SaveUserUC {
    private IUserGateway gateway;
    private ISocialGateway socialGateway;

    public SaveUserUC(IUserGateway gateway, ISocialGateway socialGateway) {
        this.gateway = gateway;
        this.socialGateway = socialGateway;
    }

    public User execute(User user){
        User savedUser = gateway.save(user);
//        if(savedUser != null) {
//            socialGateway.saveUser(savedUser.getId());
//        }
        return savedUser;
    }
}
