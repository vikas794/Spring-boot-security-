package com.example.springsecuritylearning.util;

import com.example.springsecuritylearning.model.Role;
import com.example.springsecuritylearning.model.User;
import com.example.springsecuritylearning.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        // Create a regular user
        User user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("password"))
                .email("user@example.com")
                .roles(Set.of(Role.USER))
                .build();
        userRepository.save(user);

        // Create an admin user
        User admin = User.builder()
                .username("admin")
                .password(passwordEncoder.encode("password"))
                .email("admin@example.com")
                .roles(Set.of(Role.ADMIN, Role.USER))
                .build();
        userRepository.save(admin);

        // Create a manager user
        User manager = User.builder()
                .username("manager")
                .password(passwordEncoder.encode("password"))
                .email("manager@example.com")
                .roles(Set.of(Role.MANAGER))
                .build();
        userRepository.save(manager);
    }
}
