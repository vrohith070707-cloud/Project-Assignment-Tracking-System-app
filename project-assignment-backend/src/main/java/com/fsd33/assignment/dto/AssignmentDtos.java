package com.fsd33.assignment.dto;
import jakarta.validation.constraints.NotBlank;
public class AssignmentDtos { public record AssignmentRequest(@NotBlank String projectId,@NotBlank String developerId){} }
