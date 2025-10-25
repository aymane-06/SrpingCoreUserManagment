package com.springUserManagmentSys.controller;


import com.springUserManagmentSys.dto.DTOMapper.UserDTOMapper;
import com.springUserManagmentSys.dto.UserDTO;
import com.springUserManagmentSys.entity.User;
import com.springUserManagmentSys.service.AuthService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public String register(@Valid  UserDTO userDTO) {
        User user = UserDTOMapper.toEntity(userDTO);
        try{
        authService.registerUser(user);
        }catch (RuntimeException e){
            return e.getMessage();
        }
        return "User " + user.getName() + " registered successfully";
    }

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> loginRequest, HttpSession session) {
        String email = loginRequest.get("email");
        String password = loginRequest.get("password");
        UserDTO user = authService.loginUser(email, password);
        session.setAttribute("user", user);
        Map<String, String> response = new HashMap<>();
        response.put("sessionId", session.getId());
        response.put("message", "Login successful");
        response.put("userId", user.id.toString());
        response.put("userName", user.name);
        return response;
    }

}
