package com.example.ecommerce.service;



import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.PaymentRecord;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private OrderRepository orderRepository;

    // Create a payment for an order
    public PaymentRecord createPayment(User user, Long orderId, BigDecimal amount) {
        Optional<Order> optionalOrder = orderRepository.findById(orderId);
        if (optionalOrder.isEmpty()) {
            throw new RuntimeException("Order not found");
        }

        Order order = optionalOrder.get();

        // Optional: check if the order belongs to the user
//                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   

        PaymentRecord payment = new PaymentRecord();
        payment.setOrder(order);
        payment.setProvider("SIMULATED");
        payment.setProviderPaymentId(UUID.randomUUID().toString());
        payment.setAmount(amount);
        payment.setStatus("PENDING");

        // Save payment
        paymentRepository.save(payment);

        // Simulate payment processing
        processPayment(payment);

        return payment;
    }

    // Simulate payment processing
    private void processPayment(PaymentRecord payment) {
        try {
            // Here you can integrate with actual payment gateway
            payment.setStatus("SUCCESS"); // or FAILED
            paymentRepository.save(payment);

            // Logging
            System.out.println("Payment processed: " + payment);
        } catch (Exception e) {
            payment.setStatus("FAILED");
            paymentRepository.save(payment);
            System.err.println("Payment failed: " + payment);
        }
    }
}
