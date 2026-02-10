package com.rsr.hrms.config;

import com.rsr.hrms.model.Role;
import com.rsr.hrms.model.User;
import com.rsr.hrms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123"); // In production, hash this
            admin.setRole(Role.ADMIN);
            // admin.setEmployeeId(null); // Admin doesn't necessarily need an employee
            // profile initially
            userRepository.save(admin);
            System.out.println("Default Admin User created: admin / admin123");
        }
    }
}
