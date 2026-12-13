package com.fsd33.tracker.service;

import com.fsd33.tracker.dto.AssignmentRequest;
import com.fsd33.tracker.dto.ReviewRequest;
import com.fsd33.tracker.enums.AssignmentStatus;
import com.fsd33.tracker.enums.Role;
import com.fsd33.tracker.exception.BadRequestException;
import com.fsd33.tracker.exception.ResourceNotFoundException;
import com.fsd33.tracker.model.Project;
import com.fsd33.tracker.model.ProjectAssignment;
import com.fsd33.tracker.model.User;
import com.fsd33.tracker.repository.ProjectAssignmentRepository;
import com.fsd33.tracker.repository.ProjectRepository;
import com.fsd33.tracker.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentWorkflowService {
    private final ProjectRepository projects; private final UserRepository users; private final ProjectAssignmentRepository assignments;
    public AssignmentWorkflowService(ProjectRepository p,UserRepository u,ProjectAssignmentRepository a){projects=p;users=u;assignments=a;}

    public ProjectAssignment createAssignment(AssignmentRequest request,String actorEmail){
        Project project=projects.findById(request.getProjectId()).orElseThrow(()->new ResourceNotFoundException("Project not found"));
        User developer=users.findById(request.getDeveloperId()).orElseThrow(()->new ResourceNotFoundException("Developer not found"));
        User actor=users.findByEmail(actorEmail).orElseThrow(()->new ResourceNotFoundException("Authenticated user not found"));
        if(developer.getRole()!=Role.DEVELOPER) throw new BadRequestException("Assigned user must have DEVELOPER role");
        if(actor.getRole()==Role.DEVELOPER && !actor.getId().equals(developer.getId())) throw new BadRequestException("Developers can only request assignments for themselves");
        boolean overlap=assignments.existsByDeveloperIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
            developer.getId(),List.of(AssignmentStatus.PENDING,AssignmentStatus.APPROVED),project.getEndDate(),project.getStartDate());
        if(overlap) throw new BadRequestException("Developer already has an overlapping project assignment");
        boolean pending=actor.getRole()==Role.DEVELOPER || request.isRequireApproval();
        ProjectAssignment a=new ProjectAssignment();a.setProjectId(project.getId());a.setProjectName(project.getName());
        a.setDeveloperId(developer.getId());a.setDeveloperName(developer.getName());a.setDeveloperEmail(developer.getEmail());
        a.setStartDate(project.getStartDate());a.setEndDate(project.getEndDate());
        a.setStatus(pending?AssignmentStatus.PENDING:AssignmentStatus.APPROVED);a.setRemarks(request.getRemarks());a.setUpdatedAt(LocalDateTime.now());
        return assignments.save(a);
    }

    public ProjectAssignment reviewAssignment(String id,ReviewRequest request){
        if(request.getStatus()!=AssignmentStatus.APPROVED && request.getStatus()!=AssignmentStatus.REJECTED) throw new BadRequestException("Review status must be APPROVED or REJECTED");
        ProjectAssignment a=assignments.findById(id).orElseThrow(()->new ResourceNotFoundException("Assignment not found"));
        if(a.getStatus()!=AssignmentStatus.PENDING) throw new BadRequestException("Only PENDING assignments can be reviewed");
        if(request.getStatus()==AssignmentStatus.APPROVED){
            boolean overlap=assignments.existsByDeveloperIdAndStatusInAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                a.getDeveloperId(),List.of(AssignmentStatus.APPROVED),a.getEndDate(),a.getStartDate());
            if(overlap) throw new BadRequestException("Cannot approve: developer has an overlapping approved assignment");
        }
        a.setStatus(request.getStatus());if(request.getRemarks()!=null)a.setRemarks(request.getRemarks());a.setUpdatedAt(LocalDateTime.now());
        return assignments.save(a);
    }
    public List<ProjectAssignment> getAllAssignments(){return assignments.findAll();}
    public List<ProjectAssignment> getAssignmentsForDeveloperEmail(String email){
        User d=users.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("Developer not found"));
        return assignments.findByDeveloperId(d.getId());
    }
}