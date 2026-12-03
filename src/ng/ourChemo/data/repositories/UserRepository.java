package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);

    Optional<User> findById(long id);

    Optional<User> findByUsername(String username);

    List<User> findAll();

    long count();

    void delete(User user);

    void deleteAll();
}
