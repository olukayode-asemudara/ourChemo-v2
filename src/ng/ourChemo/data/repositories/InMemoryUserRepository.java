package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryUserRepository implements UserRepository {
    private final List<User> users = new ArrayList<>();
    private long nextId = 0;

    @Override
    public User save(User user) {
        if (user.getId() == 0) {
            user.setId(++nextId);
            users.add(user);
            return user;
        }
        for (int i = 0; i < users.size(); i++) {
            if (users.get(i).getId() == user.getId()) {
                users.set(i, user);
                return user;
            }
        }
        users.add(user);
        return user;
    }

    @Override
    public Optional<User> findById(long id) {
        return users.stream()
                .filter(user -> user.getId() == id)
                .findFirst();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        if (username == null) {
            return Optional.empty();
        }
        return users.stream()
                .filter(user -> username.equals(user.getUsername()))
                .findFirst();
    }

    @Override
    public List<User> findAll() {
        return new ArrayList<>(users);
    }

    @Override
    public long count() {
        return users.size();
    }

    @Override
    public void delete(User user) {
        if (user == null) {
            return;
        }
        users.removeIf(existing -> existing.getId() == user.getId());
    }

    @Override
    public void deleteAll() {
        users.clear();
        nextId = 0;
    }
}
