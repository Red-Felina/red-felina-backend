package com.redfelina.red_felina_backend.config;

import com.redfelina.red_felina_backend.model.Role;
import com.redfelina.red_felina_backend.repository.RoleRepository;
import com.redfelina.red_felina_backend.model.User;
import com.redfelina.red_felina_backend.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {

        
        Role coord = roleRepository.findByNombre("COORDINADORA")
            .orElseGet(() -> roleRepository.save(new Role("COORDINADORA")));

        roleRepository.findByNombre("VOLUNTARIO")
            .orElseGet(() -> roleRepository.save(new Role("VOLUNTARIO")));

        
        if (!userRepository.findByEmail("admin@redfelina.com").isPresent()) {
            User admin = new User();
            admin.setNombre("Admin");
            admin.setApellido("General");
            admin.setEmail("admin@redfelina.com");
            admin.setPassword("admin123"); 
            admin.setRole(coord);

            userRepository.save(admin);
        }
    }
}