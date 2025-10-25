package com.springUserManagmentSys.service;

import com.springUserManagmentSys.Utils.PasswordUtils;
import com.springUserManagmentSys.dto.DTOMapper.UserDTOMapper;
import com.springUserManagmentSys.dto.UserDTO;
import com.springUserManagmentSys.entity.User;
import com.springUserManagmentSys.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;

    public AuthService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public void registerUser(User user) throws RuntimeException{
       Boolean existe= userRepository.existsByEmail(user.getEmail());
         if(existe){
              throw new RuntimeException("Email already in use");
         }
        String hashedPassword = PasswordUtils.hashPassword(user.getPassword());
         user.setPassword(hashedPassword);
        userRepository.save(user);
    }

    public UserDTO loginUser(String email, String password) {
       Boolean existe= userRepository.existsByEmail(email);
       if(!existe) {
           throw new RuntimeException("Invalid email or password");
       }
       User user = userRepository.findByEmail(email);
       if(PasswordUtils.matchPassword(password, user.getPassword())) {
           UserDTO userDTO = UserDTOMapper.toDTO(user);
           return userDTO;
       } else {
           throw new RuntimeException("Invalid email or password");
       }

    }
}
