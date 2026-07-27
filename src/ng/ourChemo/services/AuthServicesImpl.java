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
        if(userRequest == null) throw new IllegalArgumentException("Cannot register a null user");
        if(userRequest.getName().equals(" ") || userRequest.getName().contains(" ")) throw new IllegalArgumentException("name cannot have whitespaces or empty field");
        if(userRequest.getUsername().equals(" ") || userRequest.getUsername().contains(" ")) throw new IllegalArgumentException("username cannot have whitespaces or empty field");
        if(userRequest.getPassword().equals(" ") || userRequest.getPassword().contains(" ")) throw new IllegalArgumentException("password cannot have whitespaces or empty field");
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
