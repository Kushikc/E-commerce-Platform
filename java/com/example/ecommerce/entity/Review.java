package com.example.ecommerce.entity;
import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "reviews", uniqueConstraints = {@UniqueConstraint(columnNames = {"user_id", "product_id"})})
public class Review {
	 @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @ManyToOne private User user;
	    @ManyToOne private Product product;

	    private Integer rating; // 1..5
	    @Column(columnDefinition = "TEXT")
	    private String comment;
	    private LocalDateTime createdAt;

	    @PrePersist
	    public void prePersist() { createdAt = LocalDateTime.now(); }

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
		 * @return the user
		 */
		public User getUser() {
			return user;
		}

		/**
		 * @param user the user to set
		 */
		public void setUser(User user) {
			this.user = user;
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
		 * @return the rating
		 */
		public Integer getRating() {
			return rating;
		}

		/**
		 * @param rating the rating to set
		 */
		public void setRating(Integer rating) {
			this.rating = rating;
		}

		/**
		 * @return the comment
		 */
		public String getComment() {
			return comment;
		}

		/**
		 * @param comment the comment to set
		 */
		public void setComment(String comment) {
			this.comment = comment;
		}

		/**
		 * @return the createdAt
		 */
		public LocalDateTime getCreatedAt() {
			return createdAt;
		}

		/**
		 * @param createdAt the createdAt to set
		 */
		public void setCreatedAt(LocalDateTime createdAt) {
			this.createdAt = createdAt;
		}

		@Override
		public String toString() {
			return "Review [id=" + id + ", user=" + user + ", product=" + product + ", rating=" + rating + ", comment="
					+ comment + ", createdAt=" + createdAt + "]";
		}

		public Review() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
}
