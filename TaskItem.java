package com.taskflow.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
@Entity @Table(name="tasks")
public class TaskItem {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String title;
    @Column(length=3000) private String description;
    @Enumerated(EnumType.STRING) private TaskStatus status = TaskStatus.TODO;
    @Enumerated(EnumType.STRING) private Priority priority = Priority.MEDIUM;
    private LocalDate dueDate;
    private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne(optional=false) private Project project;
    @ManyToOne private AppUser assignee;
    public TaskItem(){}
    public Long getId(){return id;} public String getTitle(){return title;} public void setTitle(String v){title=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public TaskStatus getStatus(){return status;} public void setStatus(TaskStatus v){status=v;}
    public Priority getPriority(){return priority;} public void setPriority(Priority v){priority=v;}
    public LocalDate getDueDate(){return dueDate;} public void setDueDate(LocalDate v){dueDate=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public Project getProject(){return project;} public void setProject(Project v){project=v;}
    public AppUser getAssignee(){return assignee;} public void setAssignee(AppUser v){assignee=v;}
}
