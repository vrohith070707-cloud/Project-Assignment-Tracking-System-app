package com.fsd33.tracker.config;

import com.fsd33.tracker.enums.Role;
import com.fsd33.tracker.model.Project;
import com.fsd33.tracker.model.User;
import com.fsd33.tracker.repository.ProjectRepository;
import com.fsd33.tracker.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataSeeder implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ProjectRepository projectRepository;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(UserRepository userRepository, ProjectRepository projectRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.projectRepository = projectRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        if (userRepository.count() == 0) {
            User manager = new User();
            manager.setName("Default Manager");
            manager.setEmail("manager@fsd33.com");
            manager.setPassword(passwordEncoder.encode("Manager@123"));
            manager.setRole(Role.MANAGER);
            userRepository.save(manager);

            User dev = new User();
            dev.setName("Default Developer");
            dev.setEmail("dev@fsd33.com");
            dev.setPassword(passwordEncoder.encode("Dev@123"));
            dev.setRole(Role.DEVELOPER);
            userRepository.save(dev);
        }

        if (projectRepository.count() == 0) {
            Project p1 = new Project();
            p1.setName("Core API Migration");
            p1.setDescription("Migrate legacy services to Spring Boot");
            p1.setStartDate(LocalDate.now());
            p1.setEndDate(LocalDate.now().plusDays(30));
            projectRepository.save(p1);
        }
    }
}
