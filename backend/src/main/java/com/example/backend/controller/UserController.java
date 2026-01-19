package com.example.backend.controller;

import com.example.backend.entity.User;
import com.example.backend.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000") // allow React frontend
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository repo;

    public UserController(UserRepository repo) {
        this.repo = repo;
    }

    // READ - GET all users
    @GetMapping
    public List<User> getAll() {
        return repo.findAll();
    }

    // CREATE - POST new user
    @PostMapping
    public User save(@RequestBody User user) {
        return repo.save(user);
    }

    // UPDATE - PUT user by ID
    @PutMapping("/{id}")
    public User update(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return repo.save(user);
    }

    // DELETE - DELETE user by ID
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
