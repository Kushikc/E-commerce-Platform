package com.example.ecommerce.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "cart_items")
public class CartItem {
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne
	    @JoinColumn(name="cart_id")
	    private Cart cart;

	    @ManyToOne
	    @JoinColumn(name="product_id")
	    private Product product;

	    private Integer quantity;

	    private BigDecimal unitPrice;

		/**
		 * @return the id
		 */
		public Long getId() {
			return id;
		}

		/**
		 * @param id the id to set
		 */
		public void setId(Long id) {
			this.id = id;
		}

		/**
		 * @return the cart
		 */
		public Cart getCart() {
			return cart;
		}

		/**
		 * @param cart the cart to set
		 */
		public void setCart(Cart cart) {
			this.cart = cart;
		}

		/**
		 * @return the product
		 */
		public Product getProduct() {
			return product;
		}

		/**
		 * @param product the product to set
		 */
		public void setProduct(Product product) {
			this.product = product;
		}

		/**
		 * @return the quantity
		 */
		public Integer getQuantity() {
			return quantity;
		}

		/**
		 * @param quantity the quantity to set
		 */
		public void setQuantity(Integer quantity) {
			this.quantity = quantity;
		}

		/**
		 * @return the unitPrice
		 */
		public BigDecimal getUnitPrice() {
			return unitPrice;
		}

		/**
		 * @param unitPrice the unitPrice to set
		 */
		public void setUnitPrice(BigDecimal unitPrice) {
			this.unitPrice = unitPrice;
		}

		@Override
		public String toString() {
			return "CartItem [id=" + id + ", cart=" + cart + ", product=" + product + ", quantity=" + quantity
					+ ", unitPrice=" + unitPrice + "]";
		}

		public CartItem() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
}
