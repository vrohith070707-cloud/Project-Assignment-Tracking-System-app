package com.fsd33.tracker.dto;

import com.fsd33.tracker.enums.AssignmentStatus;
import jakarta.validation.constraints.NotNull;

public class ReviewRequest {
    @NotNull
    private AssignmentStatus status;
    private String remarks;

    public AssignmentStatus getStatus() { return status; }
    public void setStatus(AssignmentStatus status) { this.status = status; }
    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }
}
