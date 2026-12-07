package com.leonardo.socialmedia.application.usecases;

import com.leonardo.socialmedia.application.gateway.ISocialGateway;
import com.leonardo.socialmedia.application.gateway.IUserGateway;
import com.leonardo.socialmedia.domain.models.User;

import java.util.List;

public class GetFriendsUC {
    private ISocialGateway socialGateway;
    private IUserGateway userGateway;

    public GetFriendsUC(ISocialGateway socialGateway, IUserGateway userGateway) {
        this.socialGateway = socialGateway;
        this.userGateway = userGateway;
    }

    public List<User> execute(Long userId){
        List<Long> friendsId = socialGateway.getFriendsFirstKind(userId);
        return friendsId.stream()
                .map(userGateway::getById)
                .toList();
    }
}
