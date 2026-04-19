package com.example.habilitations.controller;

import com.example.habilitations.dto.AssignRoleRequest;
import com.example.habilitations.dto.CreateUserRequest;
import com.example.habilitations.entity.UserEntity;
import com.example.habilitations.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserEntity createUser(@Valid @RequestBody CreateUserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping
    public List<UserEntity> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserEntity getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @PostMapping("/{id}/roles")
    public UserEntity assignRole(@PathVariable Long id, @Valid @RequestBody AssignRoleRequest request) {
        return userService.assignRole(id, request.getRoleName());
    }

    @PutMapping("/{id}/disable")
    public UserEntity disableUser(@PathVariable Long id) {
        return userService.disableUser(id);
    }
}
