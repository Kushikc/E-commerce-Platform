package com.example.ecommerce.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import com.example.ecommerce.entity.Order;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.OrderRepository;
import com.example.ecommerce.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.assertj.core.api.Assertions.assertThat;

class OrderServiceTest {

	
	 @Mock
	    private OrderRepository orderRepository;

	    @Mock
	    private UserRepository userRepository;

	    @InjectMocks
	    private OrderService orderService;

	    private User user;

	    @BeforeEach
	    void setUp() {
	        MockitoAnnotations.openMocks(this);
	        user = new User();
	        user.setId(1L);
	        user.setEmail("test@example.com");
	    }

	    @Test
	    void testCheckout_Success() {
	        // Arrange
	        Order mockOrder = new Order();
	        mockOrder.setId(101L);

	        when(orderRepository.save(any(Order.class))).thenReturn(mockOrder);

	        // Act
	        Order result = orderService.checkout(user, "123 Street", "DISC10");

	        // Assert
	        assertThat(result).isNotNull();
	        assertThat(result.getId()).isEqualTo(101L);
	        verify(orderRepository, times(1)).save(any(Order.class));
	    }

	    @Test
	    void testCheckout_WithNullUser_ShouldThrowException() {
	        // Act + Assert
	        try {
	            orderService.checkout(null, "123 Street", "DISC10");
	        } catch (IllegalArgumentException e) {
	            assertThat(e.getMessage()).contains("User cannot be null");
	        }
	    }
	}

