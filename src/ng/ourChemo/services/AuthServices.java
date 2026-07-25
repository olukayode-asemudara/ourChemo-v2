package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponses;

public interface AuthServices {
    RegisterUserResponses registerUser(RegisterUserRequest userRequest);
}
