package com.onlinestore.service;

import com.onlinestore.entity.Order;
import com.onlinestore.entity.User;
import java.util.List;

public interface OrderService {
    Order checkout(User user);
    List<Order> getOrdersByUser(User user);
}
