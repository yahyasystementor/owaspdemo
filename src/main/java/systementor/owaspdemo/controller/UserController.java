package systementor.owaspdemo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import systementor.owaspdemo.model.User;
import systementor.owaspdemo.repository.UserRepository;
import systementor.owaspdemo.service.AuthService;

import java.util.List;

@RestController
public class UserController {

    private UserRepository repo = new UserRepository();
    private AuthService authService = new AuthService();

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {

        boolean success = authService.login(username, password);

        if(success) {
            return "Login successful";
        }

        return "Login failed";
    }

    @GetMapping("/users")
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    @GetMapping("/fetch")
    public String fetchUrl(@RequestParam String url) throws Exception {

        java.net.URL u = new java.net.URL(url);

        java.io.BufferedReader reader =
                new java.io.BufferedReader(
                        new java.io.InputStreamReader(u.openStream()));

        return reader.readLine();
    }
}