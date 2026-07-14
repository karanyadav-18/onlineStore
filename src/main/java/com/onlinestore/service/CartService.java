package com.onlinestore.service;

import com.onlinestore.dto.CartItemDto;
import com.onlinestore.entity.User;
import java.util.List;

public interface CartService {
    List<CartItemDto> getCartByUser(User user);
    List<CartItemDto> getSaveForLaterByUser(User user);
    void addToCart(User user, Long productId, Integer quantity);
    void removeFromCart(Long cartItemId);
    void saveForLater(Long cartItemId);
    void moveToCart(Long cartItemId);
    void clearCart(User user);
}
