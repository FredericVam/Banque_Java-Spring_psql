package com.example.habilitations.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String email;

    private boolean active;

    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
    private Set<Role> roles = new HashSet<>();

    // Constructeur
    public UserEntity() {
        this.dateCreation = LocalDateTime.now();
        this.active = true;
    }

    public UserEntity(String username, String email, boolean active) {
        this.username = username;
        this.email = email;
        this.active = active;
        this.dateCreation = LocalDateTime.now();
    }

    // Getters & Setters

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
        this.dateModification = LocalDateTime.now();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
        this.dateModification = LocalDateTime.now();
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
        this.dateModification = LocalDateTime.now();
    }

    public LocalDateTime getDateCreation() {
        return dateCreation;
    }

    /************* ✨ Windsurf Command ⭐ *************/
    /**
     * Gets the date of last modification of the user.
     * 
     * @return the date of last modification of the user
     */
    /******* af4a26ba-b7f6-4063-9923-d7dfdbe0da1b *******/
    public LocalDateTime getDateModification() {
        return dateModification;
    }

    public Set<Role> getRoles() {
        return roles;
    }

    public void addRole(Role role) {
        this.roles.add(role);
        this.dateModification = LocalDateTime.now();
    }

    public void removeRole(Role role) {
        this.roles.remove(role);
        this.dateModification = LocalDateTime.now();
    }
}