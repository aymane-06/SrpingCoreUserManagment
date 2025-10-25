package com.springUserManagmentSys.repository;

import com.springUserManagmentSys.entity.ENUM.Role;
import com.springUserManagmentSys.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {
    public Boolean existsByEmail(String email);
    public User findByEmail(String email);
    List<User> findByRole(Role role);

}
