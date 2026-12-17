package com.taskflow.controller;
import com.taskflow.model.*; import com.taskflow.repository.*;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/users")
public class UserController {
 private final UserRepository repo;
 public UserController(UserRepository repo){this.repo=repo;}
 @GetMapping public List<AppUser> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public AppUser create(@Valid @RequestBody AppUser user){return repo.save(user);}
 @GetMapping("/{id}") public AppUser get(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new RuntimeException("User not found: "+id));}
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}
