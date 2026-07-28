package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.DeleteUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponses;

public interface AuthServices {
    RegisterUserResponses registerUser(RegisterUserRequest userRequest);
    DeleteUserResponse deleteUser(DeleteUserRequest userRequest);
}
