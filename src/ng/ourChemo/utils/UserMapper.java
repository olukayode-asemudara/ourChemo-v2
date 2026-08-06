package ng.ourChemo.utils;

import ng.ourChemo.data.models.User;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UpdateUserResponse;

public class UserMapper {

    public static User mapUser(RegisterUserRequest userRequest){
        User user = new User();
        user.setName(userRequest.getName());
        user.setPassword(userRequest.getPassword());
        user.setUsername(userRequest.getUsername());

        return user;
    }

    public static RegisterUserResponse mapUserResponse(User user){
        RegisterUserResponse response = new RegisterUserResponse();
        response.setName(user.getName());
        response.setUsername(user.getUsername());

        return response;
    }

    public static User mapUserUpdate(User user, UpdateUserRequest request) {
        user.setName(request.getNewName());
        user.setUsername(request.getNewUsername());
        user.setPassword(request.getNewPassword());

        return user;
    }

    public static UpdateUserResponse mapUpdateUserResponse(User user) {
        UpdateUserResponse response = new UpdateUserResponse();
        response.setNewUsername(user.getUsername());
        response.setNewName(user.getName());

        return response;
    }
}
