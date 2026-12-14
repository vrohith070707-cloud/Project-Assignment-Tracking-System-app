package com.fsd33.assignment.service;
import java.util.*; import com.fsd33.assignment.dto.AssignmentDtos.AssignmentRequest; import com.fsd33.assignment.model.*; import com.fsd33.assignment.repository.*; import org.springframework.stereotype.Service;
@Service public class AssignmentService {
 private final AssignmentRepository assignments;private final UserRepository users;private final ProjectRepository projects;
 public AssignmentService(AssignmentRepository a,UserRepository u,ProjectRepository p){assignments=a;users=u;projects=p;}
 public Assignment assign(AssignmentRequest r,String manager){Project p=projects.findById(r.projectId()).orElseThrow(()->new IllegalArgumentException("Project not found"));AppUser d=users.findById(r.developerId()).orElseThrow(()->new IllegalArgumentException("Developer not found"));if(d.getRole()!=Role.DEVELOPER)throw new IllegalArgumentException("Selected user is not a developer");
 // Inclusive date overlap: existing.start <= proposed.end AND existing.end >= proposed.start.
 List<Assignment> conflicts=assignments.findByDeveloperIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(d.getId(),p.getEndDate(),p.getStartDate());
 if(!conflicts.isEmpty())throw new IllegalArgumentException("Assignment rejected: this developer already has a project during the selected dates");
 return assignments.save(new Assignment(p.getId(),d.getId(),manager,p.getStartDate(),p.getEndDate()));}
 public List<Assignment> all(){return assignments.findAll();} public List<Assignment> forDeveloper(String id){return assignments.findByDeveloperId(id);}
}
