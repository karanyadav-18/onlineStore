package com.onlinestore.service;

import com.onlinestore.dto.UserDto;
import com.onlinestore.entity.User;

public interface UserService {
    User registerUser(UserDto userDto);
    User loginUser(String username, String password);
    User findByUsername(String username);
}
