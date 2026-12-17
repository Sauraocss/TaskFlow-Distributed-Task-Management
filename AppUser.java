package com.taskflow.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
@Entity @Table(name="users")
public class AppUser {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
    @NotBlank private String name;
    @Email @NotBlank @Column(unique=true) private String email;
    @NotNull @Enumerated(EnumType.STRING) private Role role = Role.EMPLOYEE;
    public AppUser() {}
    public AppUser(String name,String email,Role role){this.name=name;this.email=email;this.role=role;}
    public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
    public String getEmail(){return email;} public void setEmail(String v){email=v;}
    public Role getRole(){return role;} public void setRole(Role v){role=v;}
}
