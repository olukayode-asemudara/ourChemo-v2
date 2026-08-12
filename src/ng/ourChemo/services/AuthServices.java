package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.*;
import ng.ourChemo.dtos.responses.*;

public interface AuthServices {
    RegisterUserResponse registerUser(RegisterUserRequest userRequest);
    DeleteUserResponse deleteUser(DeleteUserRequest userRequest);
    void deleteUsers();
    LoginUserResponse loginUser(LoginUserRequest loginRequest);
    UpdateUserResponse updateUser(UpdateUserRequest userRequest);
    LogoutUserResponse logoutUser(LogoutUserRequest logoutRequest);
}
