package com.task.auth.service;

import com.task.auth.dto.response.UserResponse;
import com.task.auth.entity.User;

import java.util.List;

public interface UserService {

    UserResponse getUserById(Long id);

    UserResponse getUserByUsername(String username);

    UserResponse getUserByEmail(String email);

    List<UserResponse> getAllUsers();

    UserResponse updateUser(Long id, User user);

    void deleteUser(Long id);

    User findUserEntityById(Long id);

    User findUserEntityByUsername(String username);

    User findUserEntityByEmail(String email);

    UserResponse convertToResponse(User user);
}
