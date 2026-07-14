package com.onlinestore.repository;

import com.onlinestore.entity.CartItem;
import com.onlinestore.entity.Product;
import com.onlinestore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserAndIsSaveForLater(User user, Boolean isSaveForLater);
    Optional<CartItem> findByUserAndProductAndIsSaveForLater(User user, Product product, Boolean isSaveForLater);
    Optional<CartItem> findByUserAndProduct(User user, Product product);
    void deleteByUserAndIsSaveForLater(User user, Boolean isSaveForLater);
}
