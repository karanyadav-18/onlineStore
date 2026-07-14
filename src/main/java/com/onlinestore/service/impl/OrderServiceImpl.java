package com.onlinestore.service.impl;

import com.onlinestore.entity.*;
import com.onlinestore.repository.CartItemRepository;
import com.onlinestore.repository.OrderRepository;
import com.onlinestore.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Override
    public Order checkout(User user) {
        List<CartItem> cartItems = cartItemRepository.findByUserAndIsSaveForLater(user, false);
        if (cartItems.isEmpty()) {
            throw new IllegalStateException("Cannot checkout empty cart");
        }

        double total = 0.0;
        for (CartItem item : cartItems) {
            Product p = item.getProduct();
            double price = p.getIsOnSale() ? p.getSalePrice() : p.getPrice();
            total += price * item.getQuantity();
        }

        // Round to 2 decimal places
        total = Math.round(total * 100.0) / 100.0;

        // Default status is Shipped
        Order order = new Order(user, LocalDate.now(), "Shipped", total);

        for (CartItem item : cartItems) {
            Product p = item.getProduct();
            double price = p.getIsOnSale() ? p.getSalePrice() : p.getPrice();
            OrderItem orderItem = new OrderItem(order, p, item.getQuantity(), price);
            order.getOrderItems().add(orderItem);
        }

        Order savedOrder = orderRepository.save(order);

        // Delete active cart items (keep save for later)
        cartItemRepository.deleteByUserAndIsSaveForLater(user, false);

        return savedOrder;
    }

    @Override
    public List<Order> getOrdersByUser(User user) {
        return orderRepository.findByUserOrderByOrderDateDesc(user);
    }
}
