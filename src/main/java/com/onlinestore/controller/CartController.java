package com.onlinestore.controller;

import com.onlinestore.dto.CartItemDto;
import com.onlinestore.entity.Order;
import com.onlinestore.entity.User;
import com.onlinestore.service.CartService;
import com.onlinestore.service.OrderService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @Autowired
    private OrderService orderService;

    @GetMapping("/cart")
    public String viewCart(HttpSession session, Model model) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        List<CartItemDto> cartItems = cartService.getCartByUser(user);
        List<CartItemDto> savedItems = cartService.getSaveForLaterByUser(user);
        List<Order> orders = orderService.getOrdersByUser(user);

        double total = cartItems.stream()
                .mapToDouble(item -> (item.getProduct().getIsOnSale() ? item.getProduct().getSalePrice() : item.getProduct().getPrice()) * item.getQuantity())
                .sum();
        total = Math.round(total * 100.0) / 100.0;

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("savedItems", savedItems);
        model.addAttribute("orders", orders);
        model.addAttribute("total", total);
        model.addAttribute("user", user);

        return "cart";
    }

    @PostMapping("/cart/add")
    public String addToCart(
            @RequestParam("productId") Long productId,
            @RequestParam(value = "quantity", defaultValue = "1") Integer quantity,
            @RequestParam(value = "buyNow", defaultValue = "false") Boolean buyNow,
            HttpSession session) {

        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }

        cartService.addToCart(user, productId, quantity);

        if (buyNow) {
            return "redirect:/cart";
        }
        return "redirect:/";
    }

    @GetMapping("/cart/remove/{id}")
    public String removeFromCart(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        cartService.removeFromCart(id);
        return "redirect:/cart";
    }

    @GetMapping("/cart/save-later/{id}")
    public String saveForLater(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        cartService.saveForLater(id);
        return "redirect:/cart";
    }

    @GetMapping("/cart/move-to-cart/{id}")
    public String moveToCart(@PathVariable("id") Long id, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/login";
        }
        cartService.moveToCart(id);
        return "redirect:/cart";
    }
}
