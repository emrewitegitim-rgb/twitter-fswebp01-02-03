package com.workintech.twitter.service;

import com.workintech.twitter.entity.User;

import java.util.List;

public interface UserService {
    User createUser(User user);
    User deleteUser(Long id);
    User getUserById(Long id);
    List<User> getAllUsers();
    User getByEmail(String email);
    User updateUser(Long id, User user);
}
