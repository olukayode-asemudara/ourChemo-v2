package ng.ourChemo.services;

import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.data.repositories.UserRepositoryImpl;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.responses.RegisterUserResponses;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AuthServiceImplTest {
    @Test
    public void testThatIRegisterChemistCountIsOne() {
        UserRepository userRepository = new UserRepositoryImpl();
        RegisterUserRequest userRequest = new RegisterUserRequest();
        userRequest.setUsername("kaysolar1");
        userRequest.setPassword("kaysolar");
        userRequest.setName("Olukayode");
        AuthServices authServices = new AuthServicesImpl();

        RegisterUserResponses userResponses = authServices.registerUser(userRequest);

        assertEquals(1, userRepository.userCount());
    }
}
