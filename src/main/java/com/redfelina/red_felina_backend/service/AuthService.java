package com.redfelina.red_felina_backend.service;

import com.redfelina.red_felina_backend.dto.LoginRequest;
import com.redfelina.red_felina_backend.entity.User;
import com.redfelina.red_felina_backend.exception.UserNotFoundException;
import com.redfelina.red_felina_backend.repository.UserRepository;
import com.redfelina.red_felina_backend.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                       JwtService jwtService,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    public Map<String, String> login(LoginRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new UserNotFoundException("Usuario no encontrado"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Contraseña incorrecta");
        }

        String token = jwtService.generateToken(user.getEmail(), user.getRole().getName());

        return Map.of("token", token);
    }
}