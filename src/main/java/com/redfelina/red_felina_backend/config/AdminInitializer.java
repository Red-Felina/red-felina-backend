package com.redfelina.red_felina_backend.config;

import com.redfelina.red_felina_backend.entity.Role;
import com.redfelina.red_felina_backend.entity.User;
import com.redfelina.red_felina_backend.repository.RoleRepository;
import com.redfelina.red_felina_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final RoleRepository roleRepo;
    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public AdminInitializer(RoleRepository roleRepo, UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.roleRepo = roleRepo;
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {

        if (roleRepo.findByName("COORDINADOR").isEmpty()) {
            roleRepo.save(new Role(null, "COORDINADOR"));
        }
        if (roleRepo.findByName("VOLUNTARIO").isEmpty()) {
            roleRepo.save(new Role(null, "VOLUNTARIO"));
        }

        userRepo.findByEmail("admin@redfelina.com").ifPresentOrElse(
            user -> {},
            () -> {
                Role adminRole = roleRepo.findByName("COORDINADOR").get();

                User admin = new User();
                admin.setName("Coordinadora");
                admin.setEmail("admin@redfelina.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setRole(adminRole);

                userRepo.save(admin);
            }
        );
    }
}