//package com.example.ecommerce.controller;
//
//import com.example.ecommerce.entity.User;
//import com.example.ecommerce.service.UserService;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//import java.util.Map;
//
//@RestController
//@RequestMapping("/api/auth")
//public class AuthController {
//
//    private final UserService userService;
//
//    public AuthController(UserService userService) {
//        this.userService = userService;
//    }
//
//    /**
//     * Handles new user registration.
//     * It creates a User entity from the request body and registers it.
//     */
//    @PostMapping("/register")
//    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
//        // Create a new User entity from the request body
//        User newUser = new User();
//        newUser.setEmail(body.get("email"));
//        newUser.setPassword(body.get("password"));
//        // This line was updated to set the 'fullName' property instead of 'username'
//        newUser.setFullName(body.getOrDefault("fullName", body.get("email")));
//
//        // Use the correct method from UserService to register the user
//        User registeredUser = userService.registerUser(newUser);
//
//        return ResponseEntity.ok(Map.of("message", "Registration successful", "email", registeredUser.getEmail()));
//    }
//
//    /**
//     * Handles user login and generates a JWT token.
//     * It uses the UserService to authenticate the user and get a JWT token.
//     */
//    @PostMapping("/login")
//    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
//        String email = body.get("email");
//        String password = body.get("password");
//
//        // Use the correct method from UserService to authenticate and get the token
//        String jwtToken = userService.authenticateAndGetToken(email, password);
//
//        // Return the token in the response body
//        return ResponseEntity.ok(Map.of("token", jwtToken));
//    }
//
//    /**
//     * Handles user logout.
//     * In a stateless JWT system, logging out is typically a client-side action
//     * of discarding the token. This endpoint serves as a simple confirmation.
//     * No server-side logic is needed to invalidate the token.
//     */
//    @PostMapping("/logout")
//    public ResponseEntity<?> logout() {
//        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
//    }
//}


package com.example.ecommerce.controller;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }

    /**
     * Handles new user registration.
     * Automatically sets ADMIN role for 'admin@example.com' and USER for others.
     */
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body) {
        User newUser = new User();
        newUser.setEmail(body.get("email"));
        newUser.setPassword(body.get("password"));
        newUser.setFullName(body.getOrDefault("fullName", body.get("email")));

        // --- Set role based on email ---
        if ("admin@example.com".equalsIgnoreCase(newUser.getEmail())) {
            newUser.setRole("ADMIN");  // admin role
        } else {
            newUser.setRole("USER");   // normal user
        }

        // Register the user
        User registeredUser = userService.registerUser(newUser);

        return ResponseEntity.ok(Map.of(
            "message", "Registration successful",
            "email", registeredUser.getEmail(),
            "role", registeredUser.getRole()
        ));
    }

    /**
     * Handles user login and generates a JWT token.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String email = body.get("email");
        String password = body.get("password");

        String jwtToken = userService.authenticateAndGetToken(email, password);

        return ResponseEntity.ok(Map.of("token", jwtToken));
    }

    /**
     * Handles user logout.
     */
    @PostMapping("/logout")
    public ResponseEntity<?> logout() {
        return ResponseEntity.ok(Map.of("message", "Logged out successfully"));
    }
}
