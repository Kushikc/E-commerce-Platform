//package com.example.ecommerce.controller;
//
//import com.example.ecommerce.entity.Cart;
//import com.example.ecommerce.entity.Order;
//import com.example.ecommerce.entity.User;
//import com.example.ecommerce.service.CartService;
//import com.example.ecommerce.service.OrderService;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/orders")
//public class CartController {
//
//	@Autowired private CartService cartService;
//
//    @PostMapping("/add")
//    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> body, HttpServletRequest request) {
//        User logged = (User) request.getAttribute("loggedUser");
//        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
//
//        Long productId = Long.valueOf(String.valueOf(body.get("productId")));
//        int qty = Integer.parseInt(String.valueOf(body.getOrDefault("quantity", 1)));
//        Cart cart = cartService.addToCart(logged, productId, qty);
//        return ResponseEntity.ok(cart);
//    }
//
//    @GetMapping
//    public ResponseEntity<?> getCart(HttpServletRequest request) {
//        User logged = (User) request.getAttribute("loggedUser");
//        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
//        Cart c = cartService.getOrCreateCart(logged);
//        return ResponseEntity.ok(c);
//    }
//}


package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Cart;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.CartService;
import com.example.ecommerce.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/cart") // Changed from /api/orders to /api/cart
public class CartController {

	@Autowired private CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<?> addToCart(@RequestBody Map<String, Object> body, HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));

        Long productId = Long.valueOf(String.valueOf(body.get("productId")));
        int qty = Integer.parseInt(String.valueOf(body.getOrDefault("quantity", 1)));
        Cart cart = cartService.addToCart(logged, productId, qty);
        return ResponseEntity.ok(cart);
    }

    @GetMapping
    public ResponseEntity<?> getCart(HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
        Cart c = cartService.getOrCreateCart(logged);
        return ResponseEntity.ok(c);
    }
}

