package com.onlinestore.controller;

import com.onlinestore.dto.UserDto;
import com.onlinestore.entity.User;
import com.onlinestore.exception.InvalidCredentialsException;
import com.onlinestore.exception.UserAlreadyExistsException;
import com.onlinestore.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String showLoginForm(HttpSession session) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        return "login";
    }

    @PostMapping("/login")
    public String login(@ModelAttribute UserDto userDto, HttpSession session, Model model) {
        try {
            User user = userService.loginUser(userDto.getUsername(), userDto.getPassword());
            session.setAttribute("user", user);
            return "redirect:/";
        } catch (InvalidCredentialsException ex) {
            model.addAttribute("error", ex.getMessage());
            return "login";
        }
    }

    @GetMapping("/register")
    public String showRegisterForm(HttpSession session, Model model) {
        if (session.getAttribute("user") != null) {
            return "redirect:/";
        }
        model.addAttribute("userDto", new UserDto());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute("userDto") UserDto userDto, Model model) {
        try {
            userService.registerUser(userDto);
            return "redirect:/login?registered=true";
        } catch (UserAlreadyExistsException | InvalidCredentialsException ex) {
            model.addAttribute("error", ex.getMessage());
            return "register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
