package com.taskflow.controller;
import com.taskflow.model.*; import com.taskflow.repository.*;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*;
import java.time.LocalDate; import java.util.List;
@RestController @RequestMapping("/api/tasks")
public class TaskController {
 private final TaskRepository tasks; private final ProjectRepository projects; private final UserRepository users;
 public TaskController(TaskRepository tasks,ProjectRepository projects,UserRepository users){this.tasks=tasks;this.projects=projects;this.users=users;}
 @GetMapping public List<TaskItem> all(@RequestParam(required=false) Long projectId){return projectId==null?tasks.findAll():tasks.findByProjectId(projectId);}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public TaskItem create(@Valid @RequestBody TaskRequest r){
   TaskItem t=new TaskItem(); t.setTitle(r.title()); t.setDescription(r.description());
   t.setStatus(r.status()==null?TaskStatus.TODO:r.status()); t.setPriority(r.priority()==null?Priority.MEDIUM:r.priority());
   t.setDueDate(r.dueDate()); t.setProject(projects.findById(r.projectId()).orElseThrow(()->new RuntimeException("Project not found")));
   if(r.assigneeId()!=null)t.setAssignee(users.findById(r.assigneeId()).orElseThrow(()->new RuntimeException("Assignee not found")));
   return tasks.save(t);
 }
 @PutMapping("/{id}") public TaskItem update(@PathVariable Long id,@Valid @RequestBody TaskRequest r){
   TaskItem t=tasks.findById(id).orElseThrow(()->new RuntimeException("Task not found: "+id));
   t.setTitle(r.title());t.setDescription(r.description());t.setStatus(r.status()==null?TaskStatus.TODO:r.status());
   t.setPriority(r.priority()==null?Priority.MEDIUM:r.priority());t.setDueDate(r.dueDate());
   t.setProject(projects.findById(r.projectId()).orElseThrow(()->new RuntimeException("Project not found")));
   t.setAssignee(r.assigneeId()==null?null:users.findById(r.assigneeId()).orElseThrow(()->new RuntimeException("Assignee not found")));
   return tasks.save(t);
 }
 @PatchMapping("/{id}/status") public TaskItem status(@PathVariable Long id,@RequestBody StatusRequest r){
   TaskItem t=tasks.findById(id).orElseThrow(()->new RuntimeException("Task not found: "+id));t.setStatus(r.status());return tasks.save(t);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){tasks.deleteById(id);}
 public record TaskRequest(@jakarta.validation.constraints.NotBlank String title,String description,TaskStatus status,Priority priority,LocalDate dueDate,@jakarta.validation.constraints.NotNull Long projectId,Long assigneeId){}
 public record StatusRequest(@jakarta.validation.constraints.NotNull TaskStatus status){}
}
