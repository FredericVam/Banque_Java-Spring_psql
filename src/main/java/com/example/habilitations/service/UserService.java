package com.example.habilitations.service;

import com.example.habilitations.dto.CreateUserRequest;
import com.example.habilitations.entity.Role;
import com.example.habilitations.entity.UserEntity;
import com.example.habilitations.repository.RoleRepository;
import com.example.habilitations.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public UserEntity createUser(CreateUserRequest request) {
        userRepository.findByUsername(request.getUsername()).ifPresent(u -> {
            throw new IllegalArgumentException("Ce username existe déjà");
        });

        userRepository.findByEmail(request.getEmail()).ifPresent(u -> {
            throw new IllegalArgumentException("Cet email existe déjà");
        });

        UserEntity user = new UserEntity(request.getUsername(), request.getEmail(), true);
        return userRepository.save(user);
    }

    public List<UserEntity> getAllUsers() {
        return userRepository.findAll();
    }

    public UserEntity getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Utilisateur introuvable"));
    }

    @Transactional
    public UserEntity assignRole(Long userId, String roleName) {
        UserEntity user = getUserById(userId);
        Role role = roleRepository.findByName(roleName)
                .orElseThrow(() -> new IllegalArgumentException("Rôle introuvable"));

        user.getRoles().add(role);
        return user;
    }

    public UserEntity disableUser(Long userId) {
        UserEntity user = getUserById(userId);
        user.setActive(false);
        return userRepository.save(user);
    }
}
