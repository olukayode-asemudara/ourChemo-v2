package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepositoryImpl implements UserRepository{
    private static List<User> users = new ArrayList<>();
    private static long count;

    @Override
    public void saveUser(User user) {
        user.setId(++count);
        users.add(user);
    }

    @Override
    public long userCount () {
        return users.size();
    }

    @Override
    public void deleteAll(){
        users.clear();
        count = 0;
    }

    @Override
    public void deleteUser(User user){
        users.remove(user);
    }

    @Override
    public User findByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }

    @Override
    public void updateUser(User updatedUser) {
        for (int index = 0; index < users.size(); index++) {
            if (users.get(index).getId() == updatedUser.getId()) {
                users.set(index, updatedUser);
                return;
            }
        }
    }
}
