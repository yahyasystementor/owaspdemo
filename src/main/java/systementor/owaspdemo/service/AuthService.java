package systementor.owaspdemo.service;

import systementor.owaspdemo.model.User;
import systementor.owaspdemo.repository.UserRepository;

public class AuthService {

    private UserRepository repo = new UserRepository();

    public boolean login(String username, String password) {

        User user = repo.findByUsername(username);

        if(user == null) {
            return false;
        }

        return user.getPassword().equals(password);
    }
}