package com.example.habilitations.service;

import com.example.habilitations.dto.CreateUserRequest;
import com.example.habilitations.entity.UserEntity;
import com.example.habilitations.repository.RoleRepository;
import com.example.habilitations.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private RoleRepository roleRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_shouldCreateUser_whenUsernameAndEmailAreNew() {
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("alice");
        request.setEmail("alice@test.com");

        when(userRepository.findByUsername("alice")).thenReturn(Optional.empty());
        when(userRepository.findByEmail("alice@test.com")).thenReturn(Optional.empty());

        UserEntity savedUser = new UserEntity("alice", "alice@test.com", true);
        when(userRepository.save(any(UserEntity.class))).thenReturn(savedUser);

        UserEntity result = userService.createUser(request);

        assertNotNull(result);
        assertEquals("alice", result.getUsername());
        assertEquals("alice@test.com", result.getEmail());
        assertTrue(result.isActive());

        verify(userRepository).save(any(UserEntity.class));
    }

    @Test
    void createUser_shouldThrowException_whenUsernameAlreadyExists() {
        CreateUserRequest request = new CreateUserRequest();
        request.setUsername("alice");
        request.setEmail("alice@test.com");

        when(userRepository.findByUsername("alice"))
                .thenReturn(Optional.of(new UserEntity("alice", "old@test.com", true)));

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> userService.createUser(request));

        assertEquals("Ce username existe déjà", exception.getMessage());
        verify(userRepository, never()).save(any(UserEntity.class));
    }
}