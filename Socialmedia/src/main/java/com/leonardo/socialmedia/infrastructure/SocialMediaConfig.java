package com.leonardo.socialmedia.infrastructure;

import com.leonardo.socialmedia.application.gateway.IPostGateway;
import com.leonardo.socialmedia.application.gateway.ISocialGateway;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.application.usecases.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SocialMediaConfig {
    @Bean
    AddFriendUC addFriendUC(ISocialGateway gateway) { return new AddFriendUC(gateway); }

    @Bean
    GetAllUserPostsUC getAllUserPostsUC(IPostGateway gateway) { return new GetAllUserPostsUC(gateway); }

    @Bean
    GetFriendsUC getFriendsUC(ISocialGateway gateway, IUserGateway userGateway) {
        return new GetFriendsUC(gateway, userGateway);
    }

    @Bean
    GetPostUC getPostUC(IPostGateway gateway) { return new GetPostUC(gateway); }

    @Bean
    PostUC postUC(IPostGateway gateway, ISocialGateway socialGateway) { return new PostUC(gateway, socialGateway); }

    @Bean
    SaveUserUC saveUserUC(IUserGateway gateway, ISocialGateway socialGateway) { return new SaveUserUC(gateway, socialGateway); }

    @Bean
    UploadImageUC uploadImageUC(IUserGateway gateway) { return new UploadImageUC(gateway); }

    @Bean
    GetUserUC getUserUC(IUserGateway gateway) { return new GetUserUC(gateway); }
}
