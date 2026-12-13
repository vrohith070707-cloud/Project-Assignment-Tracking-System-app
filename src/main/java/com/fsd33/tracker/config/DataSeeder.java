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
    private final UserRepository users; private final ProjectRepository projects; private final PasswordEncoder encoder;
    public DataSeeder(UserRepository u,ProjectRepository p,PasswordEncoder e){users=u;projects=p;encoder=e;}
    @Override public void run(String... args){
        if(!users.existsByEmail("manager@fsd33.com")){
            User u=new User();u.setName("Default Manager");u.setEmail("manager@fsd33.com");u.setPassword(encoder.encode("Manager@123"));u.setRole(Role.MANAGER);users.save(u);
        }
        if(!users.existsByEmail("dev@fsd33.com")){
            User u=new User();u.setName("Default Developer");u.setEmail("dev@fsd33.com");u.setPassword(encoder.encode("Dev@123"));u.setRole(Role.DEVELOPER);users.save(u);
        }
        if(projects.count()==0){Project p=new Project();p.setName("Core API Migration");p.setDescription("Sample project for testing");p.setStartDate(LocalDate.now());p.setEndDate(LocalDate.now().plusDays(30));projects.save(p);}
    }
}