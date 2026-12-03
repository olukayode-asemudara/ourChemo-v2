package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryUserRepositoryTest {

    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository = new InMemoryUserRepository();
    }

    @Test
    void testEmptyRepositoryCountIsZero() {
        assertEquals(0, userRepository.count());
    }

    @Test
    void testSaveAssignsIncrementingIds() {
        User first = new User(0, "Olukayode", "kayus", "secret123", false);
        User second = new User(0, "Adaobi", "ada", "secret456", false);

        User savedFirst = userRepository.save(first);
        User savedSecond = userRepository.save(second);

        assertEquals(1, savedFirst.getId());
        assertEquals(2, savedSecond.getId());
        assertEquals(2, userRepository.count());
    }

    @Test
    void testFindByUsernameReturnsMatchingUser() {
        User user = new User(0, "Olukayode", "kayus", "secret123", false);
        userRepository.save(user);

        Optional<User> found = userRepository.findByUsername("kayus");
        assertTrue(found.isPresent());
        assertEquals("Olukayode", found.get().getName());
    }

    @Test
    void testSaveExistingUserUpdatesWithoutDuplicating() {
        User user = userRepository.save(new User(0, "Olukayode", "kayus", "secret123", false));
        user.setName("Olukayode Updated");
        user.setLoggedIn(true);

        userRepository.save(user);

        assertEquals(1, userRepository.count());
        assertEquals("Olukayode Updated", userRepository.findById(user.getId()).orElseThrow().getName());
        assertTrue(userRepository.findById(user.getId()).orElseThrow().isLoggedIn());
    }

    @Test
    void testDeleteUserReducesCount() {
        User user = userRepository.save(new User(0, "Olukayode", "kayus", "secret123", false));
        assertEquals(1, userRepository.count());

        userRepository.delete(user);

        assertEquals(0, userRepository.count());
        assertTrue(userRepository.findByUsername("kayus").isEmpty());
    }

    @Test
    void testDeleteAllClearsUsersAndResetsIds() {
        userRepository.save(new User(0, "Olukayode", "kayus", "secret123", false));
        userRepository.deleteAll();

        assertEquals(0, userRepository.count());
        User next = userRepository.save(new User(0, "Adaobi", "ada", "secret456", false));
        assertEquals(1, next.getId());
    }
}
