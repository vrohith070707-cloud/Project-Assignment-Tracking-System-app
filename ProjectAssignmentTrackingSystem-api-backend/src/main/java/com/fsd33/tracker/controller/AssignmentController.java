package com.fsd33.tracker.controller;

import com.fsd33.tracker.dto.AssignmentRequest;
import com.fsd33.tracker.dto.ReviewRequest;
import com.fsd33.tracker.model.ProjectAssignment;
import com.fsd33.tracker.service.AssignmentWorkflowService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@CrossOrigin(origins = "*")
public class AssignmentController {

    private final AssignmentWorkflowService workflowService;

    public AssignmentController(AssignmentWorkflowService workflowService) {
        this.workflowService = workflowService;
    }

    @PostMapping
    public ResponseEntity<ProjectAssignment> createAssignment(
            @Valid @RequestBody AssignmentRequest request,
            Authentication authentication) {
        return ResponseEntity.ok(workflowService.createAssignment(request, authentication.getName()));
    }

    @PatchMapping("/{assignmentId}/review")
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<ProjectAssignment> reviewAssignment(
            @PathVariable Long assignmentId,
            @Valid @RequestBody ReviewRequest request) {
        return ResponseEntity.ok(workflowService.reviewAssignment(assignmentId, request));
    }

    @GetMapping
    @PreAuthorize("hasRole('MANAGER')")
    public ResponseEntity<List<ProjectAssignment>> getAllAssignments() {
        return ResponseEntity.ok(workflowService.getAllAssignments());
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('DEVELOPER')")
    public ResponseEntity<List<ProjectAssignment>> getMyAssignments(Authentication authentication) {
        return ResponseEntity.ok(workflowService.getAssignmentsForDeveloperEmail(authentication.getName()));
    }
}
