package com.example.ecommerce.controller;

import com.example.ecommerce.entity.PaymentRecord;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.PaymentService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Create a payment
    @PostMapping("/order/{orderId}")
    public ResponseEntity<?> makePayment(@PathVariable Long orderId,
                                         @RequestBody Map<String, Object> body,
                                         HttpServletRequest request) {
        User loggedUser = (User) request.getAttribute("loggedUser");
        if (loggedUser == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        }

        BigDecimal amount = new BigDecimal(String.valueOf(body.get("amount")));
        PaymentRecord payment = paymentService.createPayment(loggedUser, orderId, amount);

        return ResponseEntity.ok(Map.of(
                "message", "Payment processed",
                "payment", payment
        ));
    }
}
