package com.fsd33.tracker.dto;

import jakarta.validation.constraints.NotNull;

public class AssignmentRequest {
    @NotNull
    private Long projectId;
    @NotNull
    private Long developerId;
    private boolean requireApproval = false;
    private String remarks;

    public Long getProjectId() { return projectId; }
    public void setProjectId(Long projectId) { this.projectId = projectId; }
    public Long getDeveloperId() { return developerId; }
    public void setDeveloperId(Long developerId) { this.developerId = developerId; }
    public boolean isRequireApproval() { return requireApproval; }
    public void setRequireApproval(boolean requireApproval) { this.requireApproval = requireApproval; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
