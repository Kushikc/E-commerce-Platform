package com.example.ecommerce.service;

import com.example.ecommerce.entity.*;
import com.example.ecommerce.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class CartService {

    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    public Cart getOrCreateCart(User user) {
        return cartRepository.findByUser(user).orElseGet(() -> {
            Cart c = new Cart();
            c.setUser(user);
            return cartRepository.save(c);
        });
    }

    public Cart addToCart(User user, Long productId, int qty) {
        Product p = productRepository.findById(productId).orElseThrow();
        Cart cart = getOrCreateCart(user);
        // find existing item
        Optional<CartItem> existing = cart.getItems().stream()
                .filter(i -> i.getProduct().getId().equals(productId))
                .findFirst();
        if (existing.isPresent()) {
            CartItem it = existing.get();
            it.setQuantity(it.getQuantity() + qty);
            it.setUnitPrice(p.getPrice());
            cartItemRepository.save(it);
        } else {
            CartItem it = new CartItem();
            it.setCart(cart);
            it.setProduct(p);
            it.setQuantity(qty);
            it.setUnitPrice(p.getPrice());
            cart.getItems().add(it);
            cartItemRepository.save(it);
        }
        cart.setUpdatedAt(java.time.LocalDateTime.now());
        return cartRepository.save(cart);
    }

    public Cart clearCart(Cart cart) {
        cart.getItems().clear();
        return cartRepository.save(cart);
    }
}
