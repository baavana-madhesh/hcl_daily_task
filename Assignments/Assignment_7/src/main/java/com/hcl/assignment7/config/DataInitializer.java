
package com.hcl.assignment7.config;

import com.hcl.assignment7.user.AppUser;
import com.hcl.assignment7.user.AppUserRepository;
import com.hcl.assignment7.user.Role;
import com.hcl.assignment7.book.Book;
import com.hcl.assignment7.book.BookRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedData(
            AppUserRepository users,
            PasswordEncoder encoder,
            BookRepository books) {

        return args -> {

            if (!users.existsByUsername("admin@example.com")) {
                users.save(new AppUser(
                    "admin@example.com",
                    encoder.encode("Admin@123"),
                    Role.ADMIN
                ));
            }

            if (!users.existsByUsername("student@example.com")) {
                users.save(new AppUser(
                    "student@example.com",
                    encoder.encode("Student@123"),
                    Role.STUDENT
                ));
            }

            if (books.count() == 0) {
                books.save(new Book(
                    "Clean Code",
                    "Robert C. Martin"
                ));

                books.save(new Book(
                    "Effective Java",
                    "Joshua Bloch"
                ));
            }
        };
    }
}
