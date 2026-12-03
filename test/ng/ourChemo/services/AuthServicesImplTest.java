package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.InMemoryUserRepository;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.LogoutUserResponse;
import ng.ourChemo.dtos.responses.RegisterUserResponse;
import ng.ourChemo.exceptions.AuthenticationException;
import ng.ourChemo.exceptions.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServicesImplTest {

    private UserRepository userRepository;
    private AuthServices authServices;

    @BeforeEach
    void setUp() {
        userRepository = new InMemoryUserRepository();
        authServices = new AuthServicesImpl(userRepository);
    }

    @Test
    void testRegisterUserSavesAndAssignsId() {
        RegisterUserRequest request = new RegisterUserRequest("Olukayode", "kayus", "kayuskay");

        RegisterUserResponse response = authServices.registerUser(request);

        assertEquals(1, response.getId());
        assertEquals("kayus", response.getUsername());
        assertEquals(1, userRepository.count());
    }

    @Test
    void testRegisterRejectsBlankCredentialsAndDuplicateUsername() {
        assertThrows(ValidationException.class,
                () -> authServices.registerUser(new RegisterUserRequest(" ", " ", " ")));

        authServices.registerUser(new RegisterUserRequest("Olukayode", "kayus", "password"));

        assertThrows(ValidationException.class,
                () -> authServices.registerUser(new RegisterUserRequest("Other", "kayus", "password2")));
    }

    @Test
    void testLoginSucceedsWithValidCredentialsAndPersistsLoggedInState() {
        authServices.registerUser(new RegisterUserRequest("Olukayode", "kayus", "password"));

        LoginUserResponse response = authServices.loginUser(new LoginUserRequest("kayus", "password"));

        assertTrue(response.isLoggedIn());
        assertEquals("kayus", response.getUsername());
        User persisted = userRepository.findByUsername("kayus").orElseThrow();
        assertTrue(persisted.isLoggedIn());
    }

    @Test
    void testLoginRejectsInvalidUsernameOrPasswordWithAuthenticationException() {
        authServices.registerUser(new RegisterUserRequest("Olukayode", "kayus", "password"));

        AuthenticationException wrongPassword = assertThrows(AuthenticationException.class,
                () -> authServices.loginUser(new LoginUserRequest("kayus", "wrong")));
        assertEquals("Invalid username or password.", wrongPassword.getMessage());

        AuthenticationException wrongUsername = assertThrows(AuthenticationException.class,
                () -> authServices.loginUser(new LoginUserRequest("unknown", "password")));
        assertEquals("Invalid username or password.", wrongUsername.getMessage());
    }

    @Test
    void testLogoutSetsLoggedInToFalse() {
        authServices.registerUser(new RegisterUserRequest("Olukayode", "kayus", "password"));
        authServices.loginUser(new LoginUserRequest("kayus", "password"));

        LogoutUserResponse response = authServices.logoutUser(new LogoutUserRequest("kayus"));

        assertTrue(response.isSuccess());
        assertFalse(userRepository.findByUsername("kayus").orElseThrow().isLoggedIn());
    }

    @Test
    void testUpdateAndDeleteUser() {
        authServices.registerUser(new RegisterUserRequest("Olukayode", "kayus", "password"));

        authServices.updateUser(new UpdateUserRequest("kayus", "Kayode A.", "kay4419", "newPass"));

        User updated = userRepository.findByUsername("kay4419").orElseThrow();
        assertEquals("Kayode A.", updated.getName());

        authServices.deleteUser(new DeleteUserRequest("kay4419"));
        assertEquals(0, userRepository.count());
    }
}
