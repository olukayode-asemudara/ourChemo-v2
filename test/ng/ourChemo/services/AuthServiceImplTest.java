package ng.ourChemo.services;

import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class AuthServiceImplTest {

    private UserRepository userRepository;
    private RegisterUserRequest userRequest;
    @BeforeEach
    public void setUp(){
        userRepository = new UserRepositoryImpl();
        userRequest = new RegisterUserRequest();
    }

    @Test
    public void testThatIRegisterChemistCountIsOne() {
        userRequest.setUsername("kayus");
        userRequest.setPassword("kayuskay");
        userRequest.setName("Olukayode");
        AuthServices authServices = new AuthServicesImpl();
        RegisterUserResponses userResponses = authServices.registerUser(userRequest);

        assertEquals(1, userRepository.userCount());
    }

    @Test
    public void testEmptyUserCredentials(){
        AuthServices authServices = new AuthServicesImpl();
        assertThrows(IllegalArgumentException.class, () -> authServices.registerUser(null));
    }

    @Test
    public void testUserNameIsEmpty(){
       userRequest.setName(" ");
        userRequest.setPassword(" ");
        userRequest.setUsername(" ");
        AuthServices authServices = new AuthServicesImpl();

        assertThrows(IllegalArgumentException.class, () -> authServices.registerUser(userRequest));

    }

    @Test
    public void testUserNameHasWhiteSpaces(){
        userRequest.setName(" kaysolar  ");
        userRequest.setPassword("password");
        userRequest.setUsername("kayOne");
        AuthServices authServices = new AuthServicesImpl();

        assertThrows(IllegalArgumentException.class, () -> authServices.registerUser(userRequest));

    }

}
