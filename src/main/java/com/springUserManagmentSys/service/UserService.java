package com.springUserManagmentSys.service;

import com.springUserManagmentSys.dto.DTOMapper.UserDTOMapper;
import com.springUserManagmentSys.dto.UserDTO;
import com.springUserManagmentSys.entity.User;
import com.springUserManagmentSys.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class UserService {
    
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<UserDTO> getAllUsers(){
        List<User> users = userRepository.findAll();
        return users.stream().map(UserDTOMapper::toDTO
        ).toList();
    }
    public User getUserById(UUID id){
        Optional<User> userOptional = userRepository.findById(id);
        if(userOptional.isPresent()){
            return userOptional.get();
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    public User updateUser(UserDTO userDTO){
        Optional<User> userOptional = userRepository.findById(userDTO.getId());
        if(userOptional.isPresent()){
            User existingUser = userOptional.get();
            UserDTOMapper.updateEntityFromDTO(userDTO, existingUser);
            return userRepository.save(existingUser);
        } else {
            throw new RuntimeException("User not found with id: " + userDTO.getId());
        }
    }
    public void deleteUser(UUID id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
    
    
}
