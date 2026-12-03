package ng.ourChemo.utils;

import ng.ourChemo.data.models.User;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UpdateUserResponse;

public class UserMapper {

    public static User mapUser(RegisterUserRequest userRequest) {
        User user = new User();
        user.setName(userRequest.getName().trim());
        user.setUsername(userRequest.getUsername().trim());
        user.setPassword(userRequest.getPassword());
        user.setLoggedIn(false);
        return user;
    }

    public static RegisterUserResponse mapUserResponse(User user) {
        return new RegisterUserResponse(
                user.getId(),
                user.getName(),
                user.getUsername()
        );
    }

    public static LoginUserResponse mapLoginResponse(User user) {
        return new LoginUserResponse(
                user.getId(),
                user.getName(),
                user.getUsername(),
                user.isLoggedIn(),
                "Login successful"
        );
    }

    public static User mapUserUpdate(User user, UpdateUserRequest request) {
        if (request.getNewName() != null && !request.getNewName().trim().isEmpty()) {
            user.setName(request.getNewName().trim());
        }
        if (request.getNewUsername() != null && !request.getNewUsername().trim().isEmpty()) {
            user.setUsername(request.getNewUsername().trim());
        }
        if (request.getNewPassword() != null && !request.getNewPassword().trim().isEmpty()) {
            user.setPassword(request.getNewPassword());
        }
        return user;
    }

    public static UpdateUserResponse mapUpdateUserResponse(User user) {
        return new UpdateUserResponse(
                user.getUsername(),
                user.getName(),
                user.getUsername()
        );
    }
}
