package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepository;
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
import ng.ourChemo.exceptions.AuthenticationException;
import ng.ourChemo.exceptions.ValidationException;
import ng.ourChemo.utils.UserMapper;
import org.springframework.stereotype.Service;

@Service
public class AuthServicesImpl implements AuthServices {

    private final UserRepository userRepository;

    public AuthServicesImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public RegisterUserResponse registerUser(RegisterUserRequest userRequest) {
        if (userRequest == null) {
            throw new ValidationException("Cannot register a null user");
        }
        requireNonBlank(userRequest.getName(), "Name cannot be empty");
        requireNonBlank(userRequest.getUsername(), "Username cannot be empty");
        requireNonBlank(userRequest.getPassword(), "Password cannot be empty");

        String username = userRequest.getUsername().trim();
        if (userRepository.findByUsername(username).isPresent()) {
            throw new ValidationException("Username already exists");
        }

        User newUser = UserMapper.mapUser(userRequest);
        User saved = userRepository.save(newUser);
        return UserMapper.mapUserResponse(saved);
    }

    @Override
    public LoginUserResponse loginUser(LoginUserRequest loginRequest) {
        if (loginRequest == null) {
            throw new ValidationException("Login request cannot be null");
        }
        requireNonBlank(loginRequest.getUsername(), "Username cannot be empty");
        requireNonBlank(loginRequest.getPassword(), "Password cannot be empty");

        User user = userRepository.findByUsername(loginRequest.getUsername().trim())
                .orElseThrow(() -> new AuthenticationException("Invalid username or password."));

        if (!user.getPassword().equals(loginRequest.getPassword())) {
            throw new AuthenticationException("Invalid username or password.");
        }

        user.setLoggedIn(true);
        userRepository.save(user);
        return UserMapper.mapLoginResponse(user);
    }

    @Override
    public LogoutUserResponse logoutUser(LogoutUserRequest logoutRequest) {
        if (logoutRequest == null) {
            throw new ValidationException("Logout request cannot be null");
        }
        requireNonBlank(logoutRequest.getUsername(), "Username cannot be empty");

        User user = userRepository.findByUsername(logoutRequest.getUsername().trim())
                .orElseThrow(() -> new AuthenticationException("User does not exist"));

        if (!user.isLoggedIn()) {
            throw new AuthenticationException("User is not logged in");
        }

        user.setLoggedIn(false);
        userRepository.save(user);
        return new LogoutUserResponse(user.getUsername(), "User successfully logged out", true);
    }

    @Override
    public UpdateUserResponse updateUser(UpdateUserRequest userRequest) {
        if (userRequest == null) {
            throw new ValidationException("Cannot update a null user");
        }
        requireNonBlank(userRequest.getUsername(), "Username cannot be empty");

        User user = userRepository.findByUsername(userRequest.getUsername().trim())
                .orElseThrow(() -> new AuthenticationException("User not found"));

        if (userRequest.getNewUsername() != null && !userRequest.getNewUsername().trim().isEmpty()) {
            String newUsername = userRequest.getNewUsername().trim();
            if (!newUsername.equals(user.getUsername()) && userRepository.findByUsername(newUsername).isPresent()) {
                throw new ValidationException("Username already exists");
            }
        }

        UserMapper.mapUserUpdate(user, userRequest);
        userRepository.save(user);
        return UserMapper.mapUpdateUserResponse(user);
    }

    @Override
    public DeleteUserResponse deleteUser(DeleteUserRequest userRequest) {
        if (userRequest == null) {
            throw new ValidationException("Request cannot be null");
        }
        requireNonBlank(userRequest.getUsername(), "Username cannot be empty");

        User user = userRepository.findByUsername(userRequest.getUsername().trim())
                .orElseThrow(() -> new AuthenticationException("User does not exist"));

        userRepository.delete(user);
        return new DeleteUserResponse(user.getUsername(), "User deleted successfully");
    }

    @Override
    public void deleteUsers() {
        userRepository.deleteAll();
    }

    private void requireNonBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(message);
        }
    }
}
