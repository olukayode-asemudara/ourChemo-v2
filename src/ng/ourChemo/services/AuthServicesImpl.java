package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponses;

public class AuthServicesImpl implements AuthServices {

    UserRepository userRepository = new UserRepositoryImpl();
    @Override
    public RegisterUserResponses registerUser(RegisterUserRequest userRequest) {
        User newUser = new User();
        newUser.setUsername(userRequest.getUsername());
        newUser.setPassword(userRequest.getPassword());
        newUser.setName(userRequest.getName());
        userRepository.saveUser(newUser);

        RegisterUserResponses userResponses = new RegisterUserResponses();
        userResponses.setUsername(newUser.getUsername());
        userResponses.setName(newUser.getName());

        return userResponses;
    }


}
