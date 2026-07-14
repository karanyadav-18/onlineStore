package com.onlinestore.controller;

import com.onlinestore.entity.User;
import com.onlinestore.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class OrderController {

    @Autowired
    private OrderService orderService;

    @PostMapping("/checkout")
    public String checkout(HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        try {
            orderService.checkout(user);
            return "redirect:/cart?checkoutSuccess=true";
        } catch (IllegalStateException ex) {
            return "redirect:/cart?error=" + ex.getMessage();
        }
    }
}
