//package com.example.ecommerce.service;
//
//import com.example.ecommerce.entity.*;
//import com.example.ecommerce.repository.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//import java.math.BigDecimal;
//import java.util.List;
//import java.util.stream.Collectors;
//
//@Service
//public class OrderService {
//
//    @Autowired private CartRepository cartRepository;
//    @Autowired private OrderRepository orderRepository;
//    @Autowired private OrderItemRepository orderItemRepository;
//    @Autowired private ProductRepository productRepository;
//    @Autowired private PaymentRepository paymentRepository;
//    @Autowired private DiscountRepository discountRepository;
//
//    public Order checkout(User user, String shippingAddress, String discountCode) {
//        // 1. Fetch cart
//        Cart cart = cartRepository.findByUser(user)
//                .orElseThrow(() -> new IllegalArgumentException("Cart not found for user"));
//        if (cart.getItems().isEmpty()) {
//            throw new IllegalArgumentException("Cart is empty");
//        }
//
//        // 2. Calculate total
//        BigDecimal total = BigDecimal.ZERO;
//        for (CartItem ci : cart.getItems()) {
//            if (ci.getQuantity() > ci.getProduct().getStock()) {
//                throw new IllegalArgumentException("Insufficient stock for " + ci.getProduct().getName());
//            }
//            total = total.add(ci.getUnitPrice().multiply(BigDecimal.valueOf(ci.getQuantity())));
//        }
//
//        // 3. Apply discount
//        BigDecimal discountAmount = BigDecimal.ZERO;
//        if (discountCode != null && !discountCode.isBlank()) {
//            Discount d = discountRepository.findByCode(discountCode)
//                    .orElseThrow(() -> new IllegalArgumentException("Invalid discount"));
//            if (d.getMaxUses() != null && d.getMaxUses() > 0 && d.getUsedCount() >= d.getMaxUses()) {
//                throw new IllegalArgumentException("Discount usage limit reached");
//            }
//            if ("PERCENT".equalsIgnoreCase(d.getType())) {
//                discountAmount = total.multiply(d.getValue()).divide(BigDecimal.valueOf(100));
//            } else {
//                discountAmount = d.getValue();
//            }
//            d.setUsedCount(d.getUsedCount() + 1);
//            discountRepository.save(d);
//        }
//
//        BigDecimal finalAmount = total.subtract(discountAmount);
//
//        // 4. Create order (save first so it gets an ID)
//        Order order = new Order();
//        order.setUser(user);
//        order.setTotalAmount(total);
//        order.setDiscountAmount(discountAmount);
//        order.setFinalAmount(finalAmount);
//        order.setStatus("PLACED");
//        order.setShippingAddress(shippingAddress);
//        order = orderRepository.save(order);
//
//        // 5. Create order items
//        Order savedOrder = orderRepository.save(order);
//
//        List<OrderItem> orderItems = cart.getItems().stream().map(ci -> {
//            OrderItem oi = new OrderItem();
//            oi.setOrder(savedOrder);
//            oi.setProduct(ci.getProduct());
//            oi.setQuantity(ci.getQuantity());
//            oi.setUnitPrice(ci.getUnitPrice());
//            
//            
//           
//
//            // Decrease product stock
//            Product p = ci.getProduct();
//            p.setStock(p.getStock() - ci.getQuantity());
//            productRepository.save(p);
//
//            return oi;
//        }).collect(Collectors.toList());
//
//        // Save all order items at once
//        orderItemRepository.saveAll(orderItems);
//        order.setItems(orderItems);
//
//        // 6. Simulate payment success
//        order.setStatus("PAID");
//        orderRepository.save(order);
//
//        PaymentRecord payment = new PaymentRecord();
//        payment.setOrder(order);
//        payment.setProvider("SIMULATED");
//        payment.setProviderPaymentId("SIM-" + order.getId());
//        payment.setAmount(finalAmount);
//        payment.setStatus("SUCCESS");
//        paymentRepository.save(payment);
//
//        // 7. Clear cart
//        cart.getItems().clear();
//        cartRepository.save(cart);
//
//        return order;
//    }
//}


package com.example.ecommerce.service;

import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.OrderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private static final Logger log = LoggerFactory.getLogger(OrderService.class);

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    /**
     * Creates an order for the logged-in user.
     * address / discountCode are accepted to match the controller’s call,
     * but only set the fields your Order entity actually has (to avoid schema issues).
     */
    public Order checkout(User user, String address, String discountCode) {
        if (user == null) throw new IllegalArgumentException("User is required");

        log.info("🛒 Checkout requested by {}", user.getEmail());

        try {
            Order order = new Order();
            order.setUser(user);
            // If your Order has these fields, you can set them; otherwise leave them out.
            // order.setAddress(address);
            // order.setDiscountCode(discountCode);

            // Make sure this matches your schema; PENDING/CREATED/etc.
            order.setStatus("PENDING");

            // If your Order has totalAmount, initialize if needed:
            // order.setTotalAmount(BigDecimal.ZERO);

            Order saved = orderRepository.save(order);
            log.info("✅ Order {} created for {}", saved.getId(), user.getEmail());
            return saved;

        } catch (Exception e) {
            log.error("❌ Failed to create order for {}", user.getEmail(), e);
            throw new RuntimeException("Order creation failed");
        }
    }

    /** Needed by your PaymentController earlier */
    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found: " + id));
    }
}
