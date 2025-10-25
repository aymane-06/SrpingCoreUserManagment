package com.springUserManagmentSys.dto;

import com.springUserManagmentSys.entity.ENUM.Role;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

public class UserDTO {

    public UUID id;
    @NotBlank(message = "Username is required")
    @Size(min = 3, max = 50, message = "Username must be between {min} and {max} characters")
    public String name;
    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    public String email;
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least {min}")
    public String password;
    public Role role;
    public LocalDateTime createdAt;
    public LocalDateTime updatedAt;

    public UserDTO() {
    }
    public UserDTO(UUID id, String name, String email, String password, Role role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }


    public UUID getId() {
        return id;
    }
}
