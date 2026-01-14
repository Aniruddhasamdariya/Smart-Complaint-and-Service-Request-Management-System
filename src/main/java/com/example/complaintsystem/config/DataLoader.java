package com.example.complaintsystem.config;

import com.example.complaintsystem.model.User;
import com.example.complaintsystem.model.enums.Role;
import com.example.complaintsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    public CommandLineRunner loadData(UserRepository userRepository) {
        return args -> {
            if (userRepository.count() == 0) {

                User admin = User.builder()
                        .name("Admin User")
                        .email("admin@example.com")
                        .password("admin123")
                        .role(Role.ADMIN)
                        .build();

                User staff = User.builder()
                        .name("Staff User")
                        .email("staff@example.com")
                        .password("staff123")
                        .role(Role.STAFF)
                        .build();

                User student = User.builder()
                        .name("Student User")
                        .email("user@example.com")
                        .password("user123")
                        .role(Role.USER)
                        .build();

                userRepository.save(admin);
                userRepository.save(staff);
                userRepository.save(student);
            }
        };
    }
}

