package com.springUserManagmentSys.dto.DTOMapper;

import com.springUserManagmentSys.dto.UserDTO;
import com.springUserManagmentSys.entity.User;

public class UserDTOMapper {
    public static User toEntity(UserDTO userDTO) {
        User user = new User();
        user.setName(userDTO.name);
        user.setPassword(userDTO.password);
        user.setEmail(userDTO.email);
        user.setRole(userDTO.role);
        return user;
    }

    public static UserDTO toDTO(User user) {
        UserDTO userDTO = new UserDTO();
        userDTO.id = user.getId();
        userDTO.name = user.getName();
        userDTO.email = user.getEmail();
        userDTO.password = user.getPassword();
        userDTO.role = user.getRole();
        userDTO.createdAt = user.getCreatedAt();
        userDTO.updatedAt = user.getUpdatedAt();
        return userDTO;
    }
}
