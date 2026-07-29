package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.DeleteUserResponse;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponses;
import ng.ourChemo.dtos.responses.UpdateUserResponse;

public class AuthServicesImpl implements AuthServices {

    private final UserRepository userRepository = new UserRepositoryImpl();

    @Override
    public RegisterUserResponses registerUser(RegisterUserRequest userRequest) {
        if(userRequest == null) throw new IllegalArgumentException("Cannot register a null user");
        if(userRequest.getName().equals(" ") || userRequest.getName().contains(" ")) throw new IllegalArgumentException("name cannot have whitespaces or empty field");
        if(userRequest.getUsername().equals(" ") || userRequest.getUsername().contains(" ")) throw new IllegalArgumentException("username cannot have whitespaces or empty field");
        if(userRequest.getPassword().equals(" ") || userRequest.getPassword().contains(" ")) throw new IllegalArgumentException("password cannot have whitespaces or empty field");
        if(userRepository.findByUsername(userRequest.getUsername()) != null){
            throw new IllegalArgumentException("Username already exists");
        }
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

    @Override
    public DeleteUserResponse deleteUser(DeleteUserRequest userRequest) {
        if (userRequest == null) {
            throw new IllegalArgumentException("Request cannot be null");
        }
        User user = userRepository.findByUsername(userRequest.getUserName());
        if (user == null) {
            throw new IllegalArgumentException("User does not exist");
        }
        userRepository.deleteUser(user);
        DeleteUserResponse response = new DeleteUserResponse();
        return response;
    }

    public void deleteUsers(){
        userRepository.deleteAll();
    }

    public LoginUserResponse loginUser(LoginUserRequest loginRequest){
        if (loginRequest == null) throw new IllegalArgumentException("Login request cannot be null");
        userRepository.findByUsername(loginRequest.getUsername());
        User user = userRepository.findByUsername(loginRequest.getUsername());
        if (user == null) throw new IllegalArgumentException("User does not exist");
        if (!user.getPassword().equals(loginRequest.getPassword())) throw new IllegalArgumentException("Invalid password");
        if (user.isLoggedIn()) throw new IllegalArgumentException("User is already logged in");

        user.setLoggedIn(true);
        LoginUserResponse response = new LoginUserResponse();
        response.setUsername(user.getUsername());
        return response;
    }

    public UpdateUserResponse updateUser(UpdateUserRequest userRequest){
        if(userRequest == null) throw new IllegalArgumentException("Cannot update a null user");
        User user = userRepository.findByUsername(userRequest.getUsername());
        if (user == null) throw new IllegalArgumentException("User does not exist");

        user.setName(userRequest.getNewName());
        user.setUsername(userRequest.getNewUsername());
        user.setPassword(userRequest.getNewPassword());

        UpdateUserResponse response = new UpdateUserResponse();

        response.setNewUsername(user.getName());
        response.setUsername(user.getUsername());

        return response;
    }
}
