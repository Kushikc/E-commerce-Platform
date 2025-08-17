package com.example.ecommerce.entity;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import java.math.BigDecimal;



import static org.junit.jupiter.api.Assertions.assertEquals;

class ProductTest {

	@Test
	 void testProductEntity() {
        Product product = new Product();
        product.setId(1L);
        product.setName("Laptop");
        product.setPrice(new BigDecimal("999.99"));

        assertEquals(1L, product.getId());
        assertEquals("Laptop", product.getName());
        assertEquals(new BigDecimal("999.99"), product.getPrice());
        assertTrue(product.getPrice().compareTo(new BigDecimal("999.99")) == 0);

    }
}



