package ng.ourChemo.services;

import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.DeleteUserRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.UpdateUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AuthServiceImplTest {

    private UserRepository userRepository;
    private RegisterUserRequest userRequest;
    private AuthServices authServices;

    @BeforeEach
    public void setUp(){
        userRepository = new UserRepositoryImpl();
        userRequest = new RegisterUserRequest();
        authServices = new AuthServicesImpl();
        userRepository.deleteAll();
    }

    @Test
    public void testThatIRegisterChemistCountIsOne() {
        userRequest.setUsername("kayus");
        userRequest.setPassword("kayuskay");
        userRequest.setName("Olukayode");
        RegisterUserResponses userResponses = authServices.registerUser(userRequest);
        assertEquals(1, userRepository.userCount());
    }

    @Test
    public void testEmptyUserCredentials(){
       userRequest.setName(" ");
        userRequest.setPassword(" ");
        userRequest.setUsername(" ");
        assertThrows(IllegalArgumentException.class, () -> authServices.registerUser(userRequest));

    }

    @Test
    public void testUserNameHasWhiteSpaces(){
        userRequest.setName(" kaysolar ");
        userRequest.setPassword(" password ");
        userRequest.setUsername(" kayOne ");
        assertThrows(IllegalArgumentException.class, () -> authServices.registerUser(userRequest));
    }

    @Test
    public void testAddUsersWithSimilarCredentials() {
        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        authServices.registerUser(userRequest);

        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        assertThrows(
                IllegalArgumentException.class,
                () -> authServices.registerUser(userRequest)
        );
        assertEquals(1, userRepository.userCount());
    }

    @Test
    public void testTwoUsersWithSameNameButDifferentUserName(){
        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        authServices.registerUser(userRequest);

        RegisterUserRequest secondUser = new RegisterUserRequest();
        secondUser.setName("Kayode");
        secondUser.setUsername("ola-eri");
        secondUser.setPassword("password");
        authServices.registerUser(secondUser);
        assertEquals(2, userRepository.userCount());
    }

    @Test
    public void testCreateTwoUsersDeleteOne(){
        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        authServices.registerUser(userRequest);

        RegisterUserRequest secondUser = new RegisterUserRequest();
        secondUser.setName("Asemudara");
        secondUser.setUsername("ola-eri");
        secondUser.setPassword("password");
        authServices.registerUser(secondUser);
        DeleteUserRequest deleteRequest = new DeleteUserRequest();
        deleteRequest.setUserName("ola-eri");
        authServices.deleteUser(deleteRequest);
//        User user = userRepository.findByUsername("ola-eri");
//        userRepository.deleteUser(user);
        assertEquals(1, userRepository.userCount());
    }

    @Test
    public void testCreateTwoUsersDeleteAll(){
        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        authServices.registerUser(userRequest);

        RegisterUserRequest secondUser = new RegisterUserRequest();
        secondUser.setName("Asemudara");
        secondUser.setUsername("ola-eri");
        secondUser.setPassword("password");
        authServices.registerUser(secondUser);
        authServices.deleteUsers();

        assertEquals(0, userRepository.userCount());
    }

    @Test
    public void testRegisteredUserCanLogin() {
        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        authServices.registerUser(userRequest);

        User user = userRepository.findByUsername("kayus");
        assertFalse(user.isLoggedIn());

        LoginUserRequest loginRequest = new LoginUserRequest();
        loginRequest.setUsername("kayus");
        loginRequest.setPassword("password");

        authServices.loginUser(loginRequest);

        assertTrue(user.isLoggedIn());
    }

    @Test
    public void testRegisteredUserCanBeUpdated() {
        userRequest.setName("Kayode");
        userRequest.setUsername("kayus");
        userRequest.setPassword("password");
        authServices.registerUser(userRequest);
//        System.out.println(userRequest.getName());

        UpdateUserRequest updateRequest = new UpdateUserRequest();
        updateRequest.setUsername("kayus");
        updateRequest.setNewName("Olukayode");
        updateRequest.setNewUsername("kay4419");
        updateRequest.setNewPassword("newPassword");

        authServices.updateUser(updateRequest);

        User updatedUser = userRepository.findByUsername("kay4419");
//        System.out.println(updatedUser.getName());
        assertEquals("Olukayode", updatedUser.getName());
        assertEquals("kay4419", updatedUser.getUsername());
    }
}
