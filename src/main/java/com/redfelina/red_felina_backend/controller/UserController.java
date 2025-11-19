package com.redfelina.red_felina_backend.controller;

import com.redfelina.red_felina_backend.model.User;
import com.redfelina.red_felina_backend.service.UserService;
import java.util.Map; 
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {

        User user = new User();
        user.setNombre(body.get("nombre"));
        user.setApellido(body.get("apellido"));
        user.setEmail(body.get("email"));
        user.setPassword(body.get("password"));


        String roleName = body.get("role");

        User saved = userService.register(user, roleName);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public User login(@RequestBody LoginRequest loginRequest) {
        return userService.login(loginRequest.getEmail(), loginRequest.getPassword());
    }
}


class LoginRequest {
    private String email;
    private String password;

    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
}