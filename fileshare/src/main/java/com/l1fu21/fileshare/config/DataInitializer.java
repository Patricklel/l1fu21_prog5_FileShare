package com.l1fu21.fileshare.config;

import com.l1fu21.fileshare.entity.Role;
import com.l1fu21.fileshare.entity.User;
import com.l1fu21.fileshare.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (!this.userRepository.existsByUsername("admin")) {
            User admin = new User(
                    "admin",
                    "admin@filemanager.local",
                    this.passwordEncoder.encode("admin123"),
                    Role.ROLE_ADMIN
            );
            this.userRepository.save(admin);
        }
    }
}
