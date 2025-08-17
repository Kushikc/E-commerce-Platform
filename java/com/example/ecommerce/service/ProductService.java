//package com.example.ecommerce.service;
//
//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//
//import com.example.ecommerce.entity.Product;
//import com.example.ecommerce.repository.ProductRepository;
//
//public class ProductService {
//
//	@Autowired
//    private ProductRepository productRepository;
//
//    public List<Product> listActive() {
//        return productRepository.findByActiveTrue();
//    }
//
//    public Product getById(Long id) {
//        return productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
//    }
//
//    public Product create(Product p) {
//        return productRepository.save(p);
//    }
//
//    public Product update(Long id, Product req) {
//        Product p = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
//        p.setName(req.getName());
//        p.setDescription(req.getDescription());
//        p.setPrice(req.getPrice());
//        p.setStock(req.getStock());
//        p.setCategory(req.getCategory());
//        p.setActive(req.getActive());
//        return productRepository.save(p);
//    }
//
//    public void delete(Long id) {
//        Product p = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Product not found"));
//        productRepository.delete(p);
//    }
//}

package com.example.ecommerce.service;

import com.example.ecommerce.entity.Product;
import com.example.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // Create
    public Product create(Product product) {
        return productRepository.save(product);
    }

    // Read by ID
    public Product getById(Long id) {
        Optional<Product> product = productRepository.findById(id);
        return product.orElse(null);
    }

    // Get all products
    public List<Product> getAll() {
        return productRepository.findAll();
    }

    // Update
    public Product update(Long id, Product updatedProduct) {
        Product existing = getById(id);
        if (existing != null) {
            existing.setName(updatedProduct.getName());
            existing.setPrice(updatedProduct.getPrice());
            existing.setDescription(updatedProduct.getDescription());
            return productRepository.save(existing);
        }
        return null;
    }

    // Delete
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
    
 // Fetch products by category
    public List<Product> getByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    // Fetch only active products
    public List<Product> listActive() {
        return productRepository.findByActiveTrue();
    }
}

