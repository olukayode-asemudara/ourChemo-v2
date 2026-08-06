package ng.ourChemo.utils;

import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;

public class UserMapper {

    public static ng.ourChemo.data.models.User mapUser(RegisterUserRequest userRequest){
        ng.ourChemo.data.models.User user = new ng.ourChemo.data.models.User();
        user.setName(userRequest.getName());
        user.setPassword(userRequest.getPassword());
        user.setUsername(userRequest.getUsername());

        return user;
    }

    public static RegisterUserResponse mapUserResponse(ng.ourChemo.data.models.User user){
        RegisterUserResponse response = new RegisterUserResponse();
        response.setName(user.getName());
        response.setUsername(user.getUsername());

        return response;
    }
}
