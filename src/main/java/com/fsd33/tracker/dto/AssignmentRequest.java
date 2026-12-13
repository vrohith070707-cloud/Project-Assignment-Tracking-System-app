package com.fsd33.tracker.dto;

import jakarta.validation.constraints.NotBlank;

public class AssignmentRequest {
    @NotBlank private String projectId;
    @NotBlank private String developerId;
    private boolean requireApproval=false;
    private String remarks;
    public String getProjectId(){return projectId;} public void setProjectId(String projectId){this.projectId=projectId;}
    public String getDeveloperId(){return developerId;} public void setDeveloperId(String developerId){this.developerId=developerId;}
    public boolean isRequireApproval(){return requireApproval;} public void setRequireApproval(boolean requireApproval){this.requireApproval=requireApproval;}
    public String getRemarks(){return remarks;} public void setRemarks(String remarks){this.remarks=remarks;}
}