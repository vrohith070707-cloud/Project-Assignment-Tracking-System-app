package com.fsd33.assignment.service;
import com.fsd33.assignment.dto.AuthDtos.*; import com.fsd33.assignment.model.*; import com.fsd33.assignment.repository.UserRepository; import com.fsd33.assignment.security.JwtService; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.stereotype.Service;
@Service public class AuthService {
 private final UserRepository users; private final PasswordEncoder encoder; private final JwtService jwt;
 public AuthService(UserRepository users,PasswordEncoder encoder,JwtService jwt){this.users=users;this.encoder=encoder;this.jwt=jwt;}
 public AuthResponse register(RegisterRequest r){if(users.existsByEmailIgnoreCase(r.email()))throw new IllegalArgumentException("An account with this email already exists");AppUser u=users.save(new AppUser(r.fullName().trim(),r.email().toLowerCase(),encoder.encode(r.password()),r.role()));return response(u);}
 public AuthResponse login(LoginRequest r){AppUser u=users.findByEmailIgnoreCase(r.email()).orElseThrow(()->new IllegalArgumentException("Invalid email or password"));if(!encoder.matches(r.password(),u.getPassword()))throw new IllegalArgumentException("Invalid email or password");return response(u);}
 private AuthResponse response(AppUser u){return new AuthResponse(jwt.generate(u.getEmail(),u.getRole().name()),u.getId(),u.getFullName(),u.getEmail(),u.getRole());}
}
