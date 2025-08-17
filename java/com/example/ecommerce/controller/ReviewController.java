//package com.example.ecommerce.controller;
//
//import com.example.ecommerce.entity.Review;
//import com.example.ecommerce.entity.User;
//import com.example.ecommerce.service.ReviewService;
//import jakarta.servlet.http.HttpServletRequest;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/products/{productId}/reviews")
//public class ReviewController {
//
//	@Autowired private ReviewService reviewService;
//
//	@DeleteMapping("/{reviewId}")
//    @PostMapping
//    public ResponseEntity<?> addReview(@PathVariable Long productId, @RequestBody Map<String, Object> body, HttpServletRequest request) {
//        User logged = (User) request.getAttribute("loggedUser");
//        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
//        int rating = Integer.parseInt(String.valueOf(body.get("rating")));
//        String comment = String.valueOf(body.getOrDefault("comment", ""));
//        Review r = reviewService.addReview(logged, productId, rating, comment);
//        return ResponseEntity.ok(r);
//    }
//}

package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Review;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.ReviewService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/products/{productId}/reviews")
public class ReviewController {

    @Autowired
    private ReviewService reviewService;

    // Add or update review
    @PostMapping
    public ResponseEntity<?> addReview(@PathVariable Long productId,
                                       @RequestBody Map<String, Object> body,
                                       HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        }

        try {
            int rating = Integer.parseInt(String.valueOf(body.get("rating")));
            String comment = String.valueOf(body.getOrDefault("comment", ""));
            Review review = reviewService.addReview(logged, productId, rating, comment);
            return ResponseEntity.ok(review);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    // Delete review
    @DeleteMapping("/{reviewId}")
    public ResponseEntity<?> deleteReview(@PathVariable Long reviewId,
                                          HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) {
            return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        }

        try {
            reviewService.deleteReview(logged, reviewId);
            return ResponseEntity.ok(Map.of("message", "Review deleted successfully"));
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(Map.of("error", e.getMessage()));
        }
    }
}
