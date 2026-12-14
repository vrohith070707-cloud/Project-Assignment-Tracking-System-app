package com.fsd33.assignment.model;
import java.time.LocalDate; import org.springframework.data.annotation.Id; import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="projects")
public class Project {
 @Id private String id; private String name; private String description; private LocalDate startDate; private LocalDate endDate; private String createdBy;
 public Project(){} public Project(String name,String description,LocalDate startDate,LocalDate endDate,String createdBy){this.name=name;this.description=description;this.startDate=startDate;this.endDate=endDate;this.createdBy=createdBy;}
 public String getId(){return id;} public void setId(String v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getDescription(){return description;} public void setDescription(String v){description=v;} public LocalDate getStartDate(){return startDate;} public void setStartDate(LocalDate v){startDate=v;} public LocalDate getEndDate(){return endDate;} public void setEndDate(LocalDate v){endDate=v;} public String getCreatedBy(){return createdBy;} public void setCreatedBy(String v){createdBy=v;}
}
