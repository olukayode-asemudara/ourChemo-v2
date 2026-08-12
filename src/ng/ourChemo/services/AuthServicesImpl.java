package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.dtos.requests.*;
import ng.ourChemo.dtos.responses.*;
import ng.ourChemo.utils.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServicesImpl implements AuthServices {

    @Autowired
    private UserRepository userRepository;

    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest userRequest) {
        if(userRequest == null) throw new IllegalArgumentException("Cannot register a null user");
        if(userRequest.getName() == null || userRequest.getName().trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        if(userRequest.getUsername() == null || userRequest.getUsername().trim().isEmpty()) throw new IllegalArgumentException("Username cannot be empty");
        if(userRequest.getPassword() == null || userRequest.getPassword().trim().isEmpty()) throw new IllegalArgumentException("Password cannot be empty");
        if(userRepository.findByUsername(userRequest.getUsername()) != null){
            throw new IllegalArgumentException("Username already exists");
        }

        User newUser = UserMapper.mapUser(userRequest);
        userRepository.save(newUser);

        return UserMapper.mapUserResponse(newUser);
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
        userRepository.delete(user);
        DeleteUserResponse response = new DeleteUserResponse();
        return response;
    }

    @Override
    public void deleteUsers(){
        userRepository.deleteAll();
    }

    @Override
    public LoginUserResponse loginUser(LoginUserRequest loginRequest){
        if (loginRequest == null) throw new IllegalArgumentException("Login request cannot be null");
        User user = userRepository.findByUsername(loginRequest.getUsername());
        if (user == null) throw new IllegalArgumentException("User does not exist");
        if (!user.getPassword().equals(loginRequest.getPassword())) throw new IllegalArgumentException("Invalid password");
        if (user.isLoggedIn()) throw new IllegalArgumentException("User is already logged in");

        user.setLoggedIn(true);
        LoginUserResponse response = new LoginUserResponse();
        response.setUsername(user.getUsername());
        return response;
    }

    @Override
    public UpdateUserResponse updateUser(UpdateUserRequest userRequest) {

        if (userRequest == null) throw new IllegalArgumentException("Cannot update a null user");
        User user = userRepository.findByUsername(userRequest.getUsername());

        if (user == null) throw new IllegalArgumentException("User not found");

        UserMapper.mapUserUpdate(user, userRequest);
        userRepository.save(user);

        return UserMapper.mapUpdateUserResponse(user);
    }

    @Override
    public LogoutUserResponse logoutUser(LogoutUserRequest logoutRequest) {
        if (logoutRequest == null) throw new IllegalArgumentException("Logout request cannot be null");
        if (logoutRequest.getUsername() == null || logoutRequest.getUsername().trim().isEmpty())
            throw new IllegalArgumentException("Username cannot be empty");

        User user = userRepository.findByUsername(logoutRequest.getUsername());
        if (user == null) throw new IllegalArgumentException("User does not exist");
        if (!user.isLoggedIn()) throw new IllegalArgumentException("User is not logged in");

        user.setLoggedIn(false);
        userRepository.save(user);

        LogoutUserResponse response = new LogoutUserResponse();
        response.setMessage("User successfully logged out");
        response.setUsername(user.getUsername());
        return response;
    }
}