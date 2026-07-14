package com.onlinestore.config;

import com.onlinestore.entity.Product;
import com.onlinestore.entity.User;
import com.onlinestore.repository.ProductRepository;
import com.onlinestore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseInitializer implements CommandLineRunner {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void run(String... args) throws Exception {
        if (userRepository.findByUsername("user").isEmpty()) {
            userRepository.save(new User("user", "user@example.com", "password"));
        }

        if (productRepository.count() == 0) {
            productRepository.save(new Product(
                    "Product 1",
                    "This section provides a detailed description of the product, including its features, specifications, and any other relevant information that can help the customer make an informed decision. It should be well-written and informative, offering insight into what makes the product stand out.",
                    "Short description of product 1.",
                    29.99,
                    "Electronics",
                    false,
                    29.99,
                    "/images/placeholder.png"
            ));

            productRepository.save(new Product(
                    "Product 2",
                    "A highly rated and premium item under our Clothing section. Made with standard quality materials designed to last and provide maximum comfort.",
                    "Short description of product 2.",
                    39.99,
                    "Clothing",
                    true,
                    19.99,
                    "/images/placeholder.png"
            ));

            productRepository.save(new Product(
                    "Product 3",
                    "An essential addition to your Home & Kitchen. Highly efficient, easy to clean, and built with state of the art technology.",
                    "Short description of product 3.",
                    49.99,
                    "Home & Kitchen",
                    false,
                    49.99,
                    "/images/placeholder.png"
            ));

            productRepository.save(new Product(
                    "Product 4",
                    "Top performance gear for your sporting needs. Aerodynamic design, durable, and highly recommended by athletes.",
                    "Short description of product 4.",
                    99.99,
                    "Sports",
                    true,
                    49.99,
                    "/images/placeholder.png"
            ));
        }
    }
}
