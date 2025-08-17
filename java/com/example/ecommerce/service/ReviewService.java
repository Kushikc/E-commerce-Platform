//package com.example.ecommerce.service;
//
//
//import com.example.ecommerce.entity.*;
//import com.example.ecommerce.repository.*;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.stereotype.Service;
//
//@Service
//public class ReviewService {
//
//    @Autowired private ReviewRepository reviewRepository;
//    @Autowired private ProductRepository productRepository;
//
//    public Review addReview(User user, Long productId, int rating, String comment) {
//        Product p = productRepository.findById(productId).orElseThrow();
//        Review r = new Review();
//        r.setUser(user);
//        r.setProduct(p);
//        r.setRating(rating);
//        r.setComment(comment);
//        return reviewRepository.save(r);
//        
//       
//    }
//}

package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.Review;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.ProductRepository;
import com.example.ecommerce.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ProductRepository productRepository;

    // Add or update review
    public Review addReview(User user, Long productId, int rating, String comment) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        Optional<Review> existingReview = reviewRepository.findByUserAndProduct(user, product);
        if (existingReview.isPresent()) {
            Review review = existingReview.get();
            review.setRating(rating);
            review.setComment(comment);
            return reviewRepository.save(review);
        }

        Review review = new Review();
        review.setUser(user);
        review.setProduct(product);
        review.setRating(rating);
        review.setComment(comment);

        return reviewRepository.save(review);
    }

    // Delete review
    public void deleteReview(User user, Long reviewId) {
        Review review = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found"));

       
        reviewRepository.delete(review);
    }
}
