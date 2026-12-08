package com.workintech.twitter.service;

import com.workintech.twitter.dto.UserResponse;
import com.workintech.twitter.entity.User;

import java.util.List;

public interface UserService {
    UserResponse createUser(User user);
    UserResponse deleteUser(Long id);
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();
    UserResponse getByEmail(String email);
    UserResponse updateUser(Long id, User user);
}
