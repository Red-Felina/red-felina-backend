package com.redfelina.red_felina_backend.service;

import com.redfelina.red_felina_backend.dto.RegisterRequest;
import com.redfelina.red_felina_backend.entity.Role;
import com.redfelina.red_felina_backend.entity.User;
import com.redfelina.red_felina_backend.exception.EmailAlreadyExistsException;
import com.redfelina.red_felina_backend.mapper.UserMapper;
import com.redfelina.red_felina_backend.repository.RoleRepository;
import com.redfelina.red_felina_backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.redfelina.red_felina_backend.dto.UserResponse;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       RoleRepository roleRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse registerVolunteer(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new EmailAlreadyExistsException("El correo ya está registrado");
        }

        Role roleVol = roleRepository.findByName("VOLUNTARIO")
            .orElseThrow(() -> new RuntimeException("Rol voluntario no encontrado"));

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(roleVol);

        userRepository.save(user);

        return UserMapper.toResponse(user);
    }
}