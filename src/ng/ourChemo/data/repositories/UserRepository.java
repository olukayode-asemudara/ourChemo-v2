package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

public interface UserRepository {
    void saveUser(User user);
    void deleteAll();
    void deleteUser(User user);
//    void updateUser(User user);
    long userCount();
    User findByUsername(String username);
}
