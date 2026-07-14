package com.onlinestore.service.impl;

import com.onlinestore.dto.CartItemDto;
import com.onlinestore.dto.ProductDto;
import com.onlinestore.entity.CartItem;
import com.onlinestore.entity.Product;
import com.onlinestore.entity.User;
import com.onlinestore.exception.ResourceNotFoundException;
import com.onlinestore.repository.CartItemRepository;
import com.onlinestore.repository.ProductRepository;
import com.onlinestore.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class CartServiceImpl implements CartService {

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public List<CartItemDto> getCartByUser(User user) {
        return cartItemRepository.findByUserAndIsSaveForLater(user, false).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<CartItemDto> getSaveForLaterByUser(User user) {
        return cartItemRepository.findByUserAndIsSaveForLater(user, true).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public void addToCart(User user, Long productId, Integer quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + productId));

        // Check if item is already in cart (and NOT saved for later)
        Optional<CartItem> existingItem = cartItemRepository.findByUserAndProductAndIsSaveForLater(user, product, false);
        if (existingItem.isPresent()) {
            CartItem item = existingItem.get();
            item.setQuantity(item.getQuantity() + quantity);
            cartItemRepository.save(item);
        } else {
            CartItem newItem = new CartItem(user, product, quantity, false);
            cartItemRepository.save(newItem);
        }
    }

    @Override
    public void removeFromCart(Long cartItemId) {
        cartItemRepository.deleteById(cartItemId);
    }

    @Override
    public void saveForLater(Long cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        item.setIsSaveForLater(true);
        cartItemRepository.save(item);
    }

    @Override
    public void moveToCart(Long cartItemId) {
        CartItem item = cartItemRepository.findById(cartItemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found"));
        item.setIsSaveForLater(false);
        cartItemRepository.save(item);
    }

    @Override
    public void clearCart(User user) {
        cartItemRepository.deleteByUserAndIsSaveForLater(user, false);
    }

    private CartItemDto convertToDto(CartItem item) {
        Product p = item.getProduct();
        ProductDto productDto = new ProductDto(
                p.getId(),
                p.getName(),
                p.getDescription(),
                p.getShortDescription(),
                p.getPrice(),
                p.getCategory(),
                p.getIsOnSale(),
                p.getSalePrice(),
                p.getImageUrl()
        );
        return new CartItemDto(item.getId(), productDto, item.getQuantity(), item.getIsSaveForLater());
    }
}
