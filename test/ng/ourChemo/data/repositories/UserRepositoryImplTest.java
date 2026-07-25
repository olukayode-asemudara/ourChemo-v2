package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserRepositoryImplTest {

    @Test
    public void testThatICanAddUser() {
        UserRepository userRepository = new  UserRepositoryImpl();
        User newUser = new User();
        userRepository.saveUser(newUser);
        assertEquals(1, newUser.getId());
    }

    @Test
    public void testThatICreateTwoUsersIdBecomesTwo () {
        UserRepository userRepository = new  UserRepositoryImpl();
        User firstUser = new User();
        User secondUser = new User();
        userRepository.saveUser(firstUser);
        userRepository.saveUser(secondUser);
        assertEquals(2, secondUser.getId());
    }
}
