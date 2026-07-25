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


}
