package com.taskflow.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
@Entity
public class Project {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @Column(length=2000) private String description;
    private LocalDateTime createdAt = LocalDateTime.now();
    @ManyToOne private AppUser manager;
    public Project(){}
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getDescription(){return description;} public void setDescription(String v){description=v;}
    public LocalDateTime getCreatedAt(){return createdAt;}
    public AppUser getManager(){return manager;} public void setManager(AppUser v){manager=v;}
}
