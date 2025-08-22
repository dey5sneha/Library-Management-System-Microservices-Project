package com.sneha.user.service;

import com.sneha.user.dto.UserDTO;

import java.util.List;

public interface UserService {
    List<UserDTO> getAllUsers();
    UserDTO getUserByUsername(String username);
    UserDTO createUser(UserDTO userDTO);
    UserDTO updateUser(String username, UserDTO userDTO);
    void deleteUser(String username);
}
