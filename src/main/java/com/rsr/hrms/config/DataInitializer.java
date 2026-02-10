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
    private final com.rsr.hrms.repository.EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("admin").isEmpty()) {
            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword("admin123"); // In production, hash this
            admin.setRole(Role.ADMIN);
            userRepository.save(admin);
            System.out.println("Default Admin User created: admin / admin123");
        }

        if (employeeRepository.count() == 0) {
            com.rsr.hrms.model.Employee emp = new com.rsr.hrms.model.Employee();
            emp.setEmployeeCode("EMP001");
            emp.setFirstName("John");
            emp.setLastName("Doe");
            emp.setEmail("john@example.com");
            emp.setPhone("1234567890");
            emp.setDepartment("IT");
            emp.setDesignation("Developer");
            emp.setJoiningDate(java.time.LocalDate.now());
            employeeRepository.save(emp);
            System.out.println("Default Employee created: EMP001 / John Doe");
        }
    }
}
