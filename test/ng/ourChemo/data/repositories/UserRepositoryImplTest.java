package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataMongoTest
public class UserRepositoryImplTest {

    @Autowired
    private static UserRepository userRepository;

    @BeforeEach
    public void setUp(){
        userRepository.deleteAll();
    }

    @Test
    public void testEmptyRepository(){
        assertEquals(0, userRepository.count());
    }

    @Test
    public void testThatICanAddUser() {
        User newUser = new User();
        userRepository.save(newUser);
        assertEquals(1, newUser.getId());
    }

    @Test
    public void testThatICreateTwoUsersIdBecomesTwo () {
        User firstUser = new User();
        User secondUser = new User();
        userRepository.save(firstUser);
        userRepository.save(secondUser);
        assertEquals(2, secondUser.getId());
    }

    @Test
    public void testThatICanRemoveUser(){
        User newUser = new User();
        userRepository.save(newUser);
        assertEquals(1, userRepository.count());
        userRepository.delete(newUser);
        assertEquals(0, userRepository.count());
    }


}
