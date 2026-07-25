package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

public interface UserRepository {
    void saveUser(User user);
//    void deleteUser();
//    void updateUser();
//    User findById();
    long userCount();
}
