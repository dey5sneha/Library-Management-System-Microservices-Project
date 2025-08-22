package com.sneha.library.client;

import com.sneha.library.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "user-service")
public interface UserClient {
    @GetMapping("/users")
    List<UserDTO> getAllUsers();

    @GetMapping("/users/{username}")
    UserDTO getUserByUsername(@PathVariable("username") String username);

    @PostMapping("/users")
    UserDTO createUser(@RequestBody UserDTO userDTO);

    @PutMapping("/users/{username}")
    UserDTO updateUser(@PathVariable("username") String username, @RequestBody UserDTO userDTO);

    @DeleteMapping("/users/{username}")
    void deleteUser(@PathVariable("username") String username);
}

