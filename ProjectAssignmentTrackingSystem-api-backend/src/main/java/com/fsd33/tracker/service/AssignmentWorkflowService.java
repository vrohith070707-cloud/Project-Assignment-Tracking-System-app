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
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentWorkflowService {

    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final ProjectAssignmentRepository assignmentRepository;

    public AssignmentWorkflowService(
            ProjectRepository projectRepository,
            UserRepository userRepository,
            ProjectAssignmentRepository assignmentRepository) {
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public ProjectAssignment createAssignment(AssignmentRequest request, String actorEmail) {
        Project project = projectRepository.findById(request.getProjectId())
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));
        User developer = userRepository.findById(request.getDeveloperId())
                .orElseThrow(() -> new ResourceNotFoundException("Developer not found"));
        User actor = userRepository.findByEmail(actorEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Authenticated user not found"));

        if (developer.getRole() != Role.DEVELOPER) {
            throw new BadRequestException("Assigned user must have DEVELOPER role");
        }
        if (actor.getRole() == Role.DEVELOPER && !actor.getId().equals(developer.getId())) {
            throw new BadRequestException("Developers can only request assignments for themselves");
        }

        boolean overlaps = assignmentRepository.existsOverlappingAssignment(
                developer.getId(),
                project.getStartDate(),
                project.getEndDate(),
                List.of(AssignmentStatus.PENDING, AssignmentStatus.APPROVED)
        );
        if (overlaps) {
            throw new BadRequestException("Developer already has an overlapping project assignment");
        }

        boolean needsApproval = (actor.getRole() == Role.DEVELOPER) || request.isRequireApproval();

        ProjectAssignment assignment = new ProjectAssignment();
        assignment.setProject(project);
        assignment.setDeveloper(developer);
        assignment.setStatus(needsApproval ? AssignmentStatus.PENDING : AssignmentStatus.APPROVED);
        assignment.setRemarks(request.getRemarks());
        assignment.setUpdatedAt(LocalDateTime.now());
        return assignmentRepository.save(assignment);
    }

    @Transactional
    public ProjectAssignment reviewAssignment(Long assignmentId, ReviewRequest request) {
        if (request.getStatus() != AssignmentStatus.APPROVED && request.getStatus() != AssignmentStatus.REJECTED) {
            throw new BadRequestException("Review status must be APPROVED or REJECTED");
        }

        ProjectAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found"));

        if (assignment.getStatus() != AssignmentStatus.PENDING) {
            throw new BadRequestException("Only PENDING assignments can be reviewed");
        }

        if (request.getStatus() == AssignmentStatus.APPROVED) {
            Project project = assignment.getProject();
            boolean overlaps = assignmentRepository.existsOverlappingAssignment(
                    assignment.getDeveloper().getId(),
                    project.getStartDate(),
                    project.getEndDate(),
                    List.of(AssignmentStatus.APPROVED)
            );
            if (overlaps) {
                throw new BadRequestException("Cannot approve: developer has an overlapping approved assignment");
            }
        }

        assignment.setStatus(request.getStatus());
        if (request.getRemarks() != null) {
            assignment.setRemarks(request.getRemarks());
        }
        assignment.setUpdatedAt(LocalDateTime.now());
        return assignmentRepository.save(assignment);
    }

    public List<ProjectAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public List<ProjectAssignment> getAssignmentsForDeveloperEmail(String email) {
        User dev = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Developer not found"));
        return assignmentRepository.findByDeveloperId(dev.getId());
    }
}
