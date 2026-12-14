package com.fsd33.assignment.controller;
import java.util.List;import com.fsd33.assignment.dto.*;import com.fsd33.assignment.model.*;import com.fsd33.assignment.repository.UserRepository;import com.fsd33.assignment.service.*;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/manager") public class ManagerController {private final ProjectService projects;private final AssignmentService assignments;private final UserRepository users;public ManagerController(ProjectService p,AssignmentService a,UserRepository u){projects=p;assignments=a;users=u;}
 @PostMapping("/projects") public Project create(@RequestBody ProjectDtos.ProjectRequest r,Authentication a){return projects.create(r,a.getName());}
 @GetMapping("/projects") public List<Project> projects(){return projects.all();}
 @GetMapping("/developers") public List<AppUser> developers(){return users.findAll().stream().filter(u->u.getRole()==Role.DEVELOPER).map(u->{u.setPassword(null);return u;}).toList();}
 @PostMapping("/assignments") public Assignment assign(@RequestBody AssignmentDtos.AssignmentRequest r,Authentication a){return assignments.assign(r,a.getName());}
 @GetMapping("/assignments") public List<Assignment> assignments(){return assignments.all();}
}
