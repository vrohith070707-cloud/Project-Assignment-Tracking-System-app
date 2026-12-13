package com.fsd33.tracker.controller;

import com.fsd33.tracker.dto.ProjectRequest;
import com.fsd33.tracker.model.Project;
import com.fsd33.tracker.service.ProjectService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
@CrossOrigin(origins="*")
public class ProjectController {
    private final ProjectService service;
    public ProjectController(ProjectService service){this.service=service;}
    @PostMapping @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<Project> createProject(@Valid @RequestBody ProjectRequest request){return ResponseEntity.ok(service.createProject(request));}
    @GetMapping public ResponseEntity<List<Project>> getAllProjects(){return ResponseEntity.ok(service.getAllProjects());}
    @GetMapping("/{id}") public ResponseEntity<Project> getProject(@PathVariable String id){return ResponseEntity.ok(service.getProjectById(id));}
}