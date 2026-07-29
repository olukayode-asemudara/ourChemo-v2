package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.DeleteUserResponse;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponses;
import ng.ourChemo.dtos.responses.UpdateUserResponse;

public interface AuthServices {
    RegisterUserResponses registerUser(RegisterUserRequest userRequest);
    DeleteUserResponse deleteUser(DeleteUserRequest userRequest);
    void deleteUsers();
    LoginUserResponse loginUser(LoginUserRequest loginRequest);
    UpdateUserResponse updateUser(UpdateUserRequest userRequest);
}
