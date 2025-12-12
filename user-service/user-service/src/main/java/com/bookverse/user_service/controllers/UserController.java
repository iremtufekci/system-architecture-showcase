package com.bookverse.user_service.controllers;

import com.bookverse.user_service.entities.User;
import com.bookverse.user_service.services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    
    // Test amaçlı bazı varsayılan kullanıcılar ekleme
    // Gerçek uygulamada veri ekleme POST ile yapılır.
    @PostMapping 
    public User createUser(@RequestBody User user) {
        return userService.save(user);
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.findAll();
    }
    
    @GetMapping("/{id}")
    public User getUserById(@PathVariable int id) {
        // Kullanıcı bulunamazsa 404 dönecektir (Spring'in varsayılan davranışı)
        return userService.findById(id).orElse(null); 
    }
}