package com.springUserManagmentSys.dto.DTOMapper;

import com.springUserManagmentSys.dto.UserDTO;
import com.springUserManagmentSys.entity.User;

public class UserDTOMapper {
    /**
     * Updates the given User entity with non-null fields from the UserDTO.
     * Only fields present (non-null) in the DTO will be set on the entity.
     */
    public static void updateEntityFromDTO(UserDTO dto, User entity) {
        if (dto.name != null) entity.setName(dto.name);
        if (dto.email != null) entity.setEmail(dto.email);
        if (dto.role != null) entity.setRole(dto.role);
        if (dto.password != null) entity.setPassword(dto.password);
    }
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
        userDTO.role = user.getRole();
        userDTO.createdAt = user.getCreatedAt();
        userDTO.updatedAt = user.getUpdatedAt();
        return userDTO;
    }
}
