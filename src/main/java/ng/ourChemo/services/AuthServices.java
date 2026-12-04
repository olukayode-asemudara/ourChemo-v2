package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.DeleteUserResponse;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.LogoutUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.dtos.responses.UpdateUserResponse;

public interface AuthServices {
    RegisterUserResponse registerUser(RegisterUserRequest userRequest);

    LoginUserResponse loginUser(LoginUserRequest loginRequest);

    LogoutUserResponse logoutUser(LogoutUserRequest logoutRequest);

    UpdateUserResponse updateUser(UpdateUserRequest userRequest);

    DeleteUserResponse deleteUser(DeleteUserRequest userRequest);

    void deleteUsers();
}
