package com.campus.secondhand.service;

import com.campus.secondhand.dto.UserDTO;
import com.campus.secondhand.entity.User;

public interface UserService {
    User register(User user);
    User login(String username, String password);
    UserDTO getUserById(Long id);
    User updateUser(User user);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
    boolean existsByPhone(String phone);
}