//package com.example.ecommerce.controller;
//
//
//import com.example.ecommerce.entity.Order;
//import com.example.ecommerce.entity.User;
//import com.example.ecommerce.service.OrderService;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/orders")
//public class OrderController {
//  
//	 @Autowired private OrderService orderService;
//
//	    @PostMapping("/checkout")
//	    public ResponseEntity<?> checkout(@RequestBody Map<String, String> body, HttpServletRequest request) {
//	        User logged = (User) request.getAttribute("loggedUser");
//	        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
//	        String address = body.get("address");
//	        String discountCode = body.get("discountCode");
//	        Order order = orderService.checkout(logged, address, discountCode);
//	        return ResponseEntity.ok(order);
//	    }
//}


package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.OrderService;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private static final Logger log = LoggerFactory.getLogger(OrderController.class);

    private final OrderService orderService;
    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @PostMapping("/checkout")
    public ResponseEntity<?> checkout(@RequestBody Map<String, Object> body,
                                      HttpServletRequest request) {
        // Your JWT filter puts the User entity here:
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        }

        String address = String.valueOf(body.getOrDefault("address", ""));
        String discountCode = String.valueOf(body.getOrDefault("discountCode", ""));

        log.info("Checkout API called by {}", logged.getEmail());

        Order order = orderService.checkout(logged, address, discountCode);
       
        return ResponseEntity.ok(order);
    }
}



