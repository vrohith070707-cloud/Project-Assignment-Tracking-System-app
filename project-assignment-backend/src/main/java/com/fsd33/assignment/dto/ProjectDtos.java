package com.fsd33.assignment.dto;
import java.time.LocalDate; import jakarta.validation.constraints.*;
public class ProjectDtos { public record ProjectRequest(@NotBlank String name,String description,@NotNull LocalDate startDate,@NotNull LocalDate endDate){} }
