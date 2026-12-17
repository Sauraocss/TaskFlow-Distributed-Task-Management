package com.taskflow.controller;
import com.taskflow.model.*; import com.taskflow.repository.*;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/projects")
public class ProjectController {
 private final ProjectRepository projects; private final UserRepository users;
 public ProjectController(ProjectRepository projects,UserRepository users){this.projects=projects;this.users=users;}
 @GetMapping public List<Project> all(){return projects.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Project create(@Valid @RequestBody ProjectRequest r){
   Project p=new Project(); p.setName(r.name()); p.setDescription(r.description());
   if(r.managerId()!=null)p.setManager(users.findById(r.managerId()).orElseThrow(()->new RuntimeException("Manager not found")));
   return projects.save(p);
 }
 @GetMapping("/{id}") public Project get(@PathVariable Long id){return projects.findById(id).orElseThrow(()->new RuntimeException("Project not found: "+id));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){projects.deleteById(id);}
 public record ProjectRequest(@jakarta.validation.constraints.NotBlank String name,String description,Long managerId){}
}
