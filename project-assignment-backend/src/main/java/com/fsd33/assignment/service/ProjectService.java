package com.fsd33.assignment.service;
import java.time.LocalDate; import java.util.List; import com.fsd33.assignment.dto.ProjectDtos.ProjectRequest; import com.fsd33.assignment.model.Project; import com.fsd33.assignment.repository.ProjectRepository; import org.springframework.stereotype.Service;
@Service public class ProjectService {private final ProjectRepository projects;public ProjectService(ProjectRepository p){projects=p;}
 public Project create(ProjectRequest r,String manager){validate(r.startDate(),r.endDate());return projects.save(new Project(r.name().trim(),r.description(),r.startDate(),r.endDate(),manager));}
 public List<Project> all(){return projects.findAll();} public Project get(String id){return projects.findById(id).orElseThrow(()->new IllegalArgumentException("Project not found"));}
 public static void validate(LocalDate s,LocalDate e){if(e.isBefore(s))throw new IllegalArgumentException("End date must be on or after start date");}
}
