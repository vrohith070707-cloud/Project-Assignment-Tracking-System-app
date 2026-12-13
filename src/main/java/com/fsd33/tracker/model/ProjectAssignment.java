package com.fsd33.tracker.model;

import com.fsd33.tracker.enums.AssignmentStatus;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Document(collection = "assignments")
public class ProjectAssignment {
    @Id private String id;
    private String projectId;
    private String projectName;
    private String developerId;
    private String developerName;
    private String developerEmail;
    private LocalDate startDate;
    private LocalDate endDate;
    private AssignmentStatus status = AssignmentStatus.PENDING;
    private String remarks;
    private LocalDateTime updatedAt = LocalDateTime.now();
    public String getId(){return id;} public void setId(String id){this.id=id;}
    public String getProjectId(){return projectId;} public void setProjectId(String projectId){this.projectId=projectId;}
    public String getProjectName(){return projectName;} public void setProjectName(String projectName){this.projectName=projectName;}
    public String getDeveloperId(){return developerId;} public void setDeveloperId(String developerId){this.developerId=developerId;}
    public String getDeveloperName(){return developerName;} public void setDeveloperName(String developerName){this.developerName=developerName;}
    public String getDeveloperEmail(){return developerEmail;} public void setDeveloperEmail(String developerEmail){this.developerEmail=developerEmail;}
    public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate startDate){this.startDate=startDate;}
    public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate endDate){this.endDate=endDate;}
    public AssignmentStatus getStatus(){return status;} public void setStatus(AssignmentStatus status){this.status=status;}
    public String getRemarks(){return remarks;} public void setRemarks(String remarks){this.remarks=remarks;}
    public LocalDateTime getUpdatedAt(){return updatedAt;} public void setUpdatedAt(LocalDateTime updatedAt){this.updatedAt=updatedAt;}
}