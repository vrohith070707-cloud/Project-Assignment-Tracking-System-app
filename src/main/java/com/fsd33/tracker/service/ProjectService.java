package com.fsd33.tracker.service;

import com.fsd33.tracker.dto.ProjectRequest;
import com.fsd33.tracker.exception.BadRequestException;
import com.fsd33.tracker.exception.ResourceNotFoundException;
import com.fsd33.tracker.model.Project;
import com.fsd33.tracker.repository.ProjectRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;
    public ProjectService(ProjectRepository projectRepository){this.projectRepository=projectRepository;}
    public Project createProject(ProjectRequest request){
        if(request.getEndDate().isBefore(request.getStartDate())) throw new BadRequestException("End date cannot be before start date");
        Project p=new Project();p.setName(request.getName());p.setDescription(request.getDescription());
        p.setStartDate(request.getStartDate());p.setEndDate(request.getEndDate());return projectRepository.save(p);
    }
    public List<Project> getAllProjects(){return projectRepository.findAll();}
    public Project getProjectById(String id){return projectRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Project not found"));}
}