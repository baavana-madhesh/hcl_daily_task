
package com.jfs57.auth_service.config;

import com.jfs57.auth_service.entity.Role;
import com.jfs57.auth_service.entity.User;
import com.jfs57.auth_service.repository.UserRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Locale;

@Configuration
public class AdminInitializer {

    @Bean
    public CommandLineRunner createInitialAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            @Value("${app.admin.name}") String name,
            @Value("${app.admin.email}") String email,
            @Value("${app.admin.password}") String password) {

        return args -> {

            if (name == null || name.isBlank()
                    || email == null || email.isBlank()
                    || password == null || password.isBlank()) {
                throw new IllegalStateException(
                        "Initial ADMIN credentials must be configured."
                );
            }

            String normalizedEmail =
                    email.trim().toLowerCase(Locale.ROOT);

            if (userRepository.existsByEmail(normalizedEmail)) {
                System.out.println("Initial ADMIN already exists.");
                return;
            }

            User admin = new User();
            admin.setName(name.trim());
            admin.setEmail(normalizedEmail);
            admin.setRole(Role.ADMIN);
            admin.setPassword(passwordEncoder.encode(password));

            userRepository.save(admin);

            System.out.println("Initial ADMIN created successfully.");
        };
    }
}
