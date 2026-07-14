package com.onlinestore.service.impl;

import com.onlinestore.dto.UserDto;
import com.onlinestore.entity.User;
import com.onlinestore.exception.InvalidCredentialsException;
import com.onlinestore.exception.UserAlreadyExistsException;
import com.onlinestore.repository.UserRepository;
import com.onlinestore.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public User registerUser(UserDto userDto) {
        if (!userDto.getPassword().equals(userDto.getConfirmPassword())) {
            throw new InvalidCredentialsException("Passwords do not match!");
        }

        Optional<User> existingUser = userRepository.findByUsername(userDto.getUsername());
        if (existingUser.isPresent()) {
            throw new UserAlreadyExistsException("Username is already taken!");
        }

        Optional<User> existingEmail = userRepository.findByEmail(userDto.getEmail());
        if (existingEmail.isPresent()) {
            throw new UserAlreadyExistsException("Email is already registered!");
        }

        User user = new User(userDto.getUsername(), userDto.getEmail(), userDto.getPassword());
        return userRepository.save(user);
    }

    @Override
    public User loginUser(String username, String password) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new InvalidCredentialsException("Invalid Username or Password"));

        if (!user.getPassword().equals(password)) {
            throw new InvalidCredentialsException("Invalid Username or Password");
        }

        return user;
    }

    @Override
    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new InvalidCredentialsException("User not found"));
    }
}
