package com.fsd33.assignment.dto;
import com.fsd33.assignment.model.Role; import jakarta.validation.constraints.*;
public class AuthDtos {
 public record RegisterRequest(@NotBlank String fullName,@Email @NotBlank String email,@Size(min=8) String password,@NotNull Role role){}
 public record LoginRequest(@Email @NotBlank String email,@NotBlank String password){}
 public record AuthResponse(String token,String id,String fullName,String email,Role role){}
}
