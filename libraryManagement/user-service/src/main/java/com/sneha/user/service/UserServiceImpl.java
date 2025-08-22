package com.sneha.user.service;

import com.sneha.user.dto.UserDTO;
import com.sneha.user.entity.User;
import com.sneha.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserDTO getUserByUsername(String username) {
        User user = userRepository.findById(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        return convertToDTO(user);
    }

    @Override
    public UserDTO createUser(UserDTO userDTO) {
        User user = convertToEntity(userDTO);
        return convertToDTO(userRepository.save(user));
    }

    @Override
    public UserDTO updateUser(String username, UserDTO userDTO) {
        User existingUser = userRepository.findById(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        existingUser.setEmail(userDTO.getEmail());
        existingUser.setName(userDTO.getName());
        return convertToDTO(userRepository.save(existingUser));
    }

    @Override
    public void deleteUser(String username) {
        userRepository.deleteById(username);
    }

    private UserDTO convertToDTO(User user) {
        return UserDTO.builder()
                .username(user.getUsername())
                .email(user.getEmail())
                .name(user.getName())
                .build();
    }

    private User convertToEntity(UserDTO dto) {
        return User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .name(dto.getName())
                .build();
    }
}

