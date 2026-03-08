package systementor.owaspdemo.repository;
import systementor.owaspdemo.model.User;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {

    private List<User> users = new ArrayList<>();

    public UserRepository() {

        users.add(new User(1L, "admin", "admin123", "ADMIN"));
        users.add(new User(2L, "user", "password", "USER"));
    }

    public List<User> findAll() {
        return users;
    }

    public User findByUsername(String username) {

        for(User u : users) {
            if(u.getUsername().equals(username)) {
                return u;
            }
        }

        return null;
    }
}