package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class UserRepositoryImplTest {

    private static UserRepository userRepository;

    @BeforeEach
    public void setUp(){
        userRepository = new UserRepositoryImpl();
        userRepository.deleteAll();
    }

    @Test
    public void testEmptyRepository(){
        assertEquals(0, userRepository.userCount());
    }

    @Test
    public void testThatICanAddUser() {
        User newUser = new User();
        userRepository.saveUser(newUser);
        assertEquals(1, newUser.getId());
    }

    @Test
    public void testThatICreateTwoUsersIdBecomesTwo () {
        User firstUser = new User();
        User secondUser = new User();
        userRepository.saveUser(firstUser);
        userRepository.saveUser(secondUser);
        assertEquals(2, secondUser.getId());
    }

    @Test
    public void testThatICanRemoveUser(){
        User newUser = new User();
        userRepository.saveUser(newUser);
        assertEquals(1, userRepository.userCount());
        userRepository.deleteUser(newUser);
        assertEquals(0, userRepository.userCount());
    }


}
