package com.springUserManagmentSys.controller;

import com.springUserManagmentSys.dto.DTOMapper.UserDTOMapper;
import com.springUserManagmentSys.dto.UserDTO;
import com.springUserManagmentSys.entity.User;
import com.springUserManagmentSys.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/users")
    public List<UserDTO> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/users/{id}")
    public UserDTO getUserById(@PathVariable UUID id) {

        User user = userService.getUserById(id);
        return UserDTOMapper.toDTO(user);
    }


    @DeleteMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable UUID id) {
        try {
            userService.deleteUser(id);
            return "User with id " + id + " deleted successfully.";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @PutMapping("/users/update/{id}")
    public String updateUser(@PathVariable UUID id, UserDTO userDTO) {
        try {
            userDTO.id = id;
            userService.updateUser(userDTO);
            return "User with id " + id + " updated successfully.";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

}
