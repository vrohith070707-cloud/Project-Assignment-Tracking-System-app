package com.fsd33.assignment.model;
import java.time.LocalDate; import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="assignments")
public class Assignment {
 @Id private String id; private String projectId; private String developerId; private String managerId; private LocalDate startDate; private LocalDate endDate; private LocalDate assignedAt;
 public Assignment(){} public Assignment(String projectId,String developerId,String managerId,LocalDate startDate,LocalDate endDate){this.projectId=projectId;this.developerId=developerId;this.managerId=managerId;this.startDate=startDate;this.endDate=endDate;this.assignedAt=LocalDate.now();}
 public String getId(){return id;} public void setId(String v){id=v;} public String getProjectId(){return projectId;} public void setProjectId(String v){projectId=v;} public String getDeveloperId(){return developerId;} public void setDeveloperId(String v){developerId=v;} public String getManagerId(){return managerId;} public void setManagerId(String v){managerId=v;} public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;} public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;} public LocalDate getAssignedAt(){return assignedAt;} public void setAssignedAt(LocalDate v){assignedAt=v;}
}
