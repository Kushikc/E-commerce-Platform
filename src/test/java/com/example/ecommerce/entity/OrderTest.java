package com.example.ecommerce.entity;

import static org.junit.jupiter.api.Assertions.*;

import java.math.BigDecimal;

import org.junit.jupiter.api.Test;

class OrderTest {


    @Test
    void testOrderCreationAndGetters() {
        // Arrange
        Order order = new Order();
        Long orderId = 1L;
        BigDecimal totalAmount = new BigDecimal("125.50");
        BigDecimal discountAmount = new BigDecimal("10.00");
        BigDecimal finalAmount = new BigDecimal("115.50");
        String address = "123 Main St, Anytown, USA";
        
        // Act
        order.setId(orderId);
        order.setTotalAmount(totalAmount);
        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);
        order.setShippingAddress(address); // This is the correct method name
        
        // Assert
        assertNotNull(order);
        assertEquals(orderId, order.getId());
        assertEquals(totalAmount, order.getTotalAmount());
        assertEquals(discountAmount, order.getDiscountAmount());
        assertEquals(finalAmount, order.getFinalAmount());
        assertEquals(address, order.getShippingAddress());

}
}
