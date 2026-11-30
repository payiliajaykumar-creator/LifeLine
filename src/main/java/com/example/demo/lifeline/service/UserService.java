package com.example.demo.lifeline.service;

import java.util.List;

import com.example.demo.lifeline.model.User;
import com.example.demo.lifeline.dto.UserResponseDTO;

public interface UserService {

    UserResponseDTO registerUser(User user);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long userId);

    UserResponseDTO getUserByEmail(String email);

    void deleteUser(Long userId);
}