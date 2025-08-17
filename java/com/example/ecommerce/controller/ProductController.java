package com.example.ecommerce.controller;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.ProductService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired private ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> list(@RequestParam(value="category", required=false) String category) {
        if (category != null && !category.isBlank()) {
            return ResponseEntity.ok(productService.getByCategory(category));
        }
        return ResponseEntity.ok(productService.listActive());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> get(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getById(id));
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Product req, HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) return ResponseEntity.status(401).body(Map.of("error", "Unauthorized"));
        if (!"ADMIN".equalsIgnoreCase(logged.getRole())) return ResponseEntity.status(403).body(Map.of("error", "Forbidden"));
        Product saved = productService.create(req);
        return ResponseEntity.status(201).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Product req, HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
        if (!"ADMIN".equalsIgnoreCase(logged.getRole())) return ResponseEntity.status(403).body(Map.of("error", "Forbidden"));
        return ResponseEntity.ok(productService.update(id, req));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, HttpServletRequest request) {
        User logged = (User) request.getAttribute("loggedUser");
        if (logged == null) return ResponseEntity.status(401).body(Map.of("error","Unauthorized"));
        if (!"ADMIN".equalsIgnoreCase(logged.getRole())) return ResponseEntity.status(403).body(Map.of("error", "Forbidden"));
        productService.delete(id);
        return ResponseEntity.ok(Map.of("message", "Deleted"));
    }
}

