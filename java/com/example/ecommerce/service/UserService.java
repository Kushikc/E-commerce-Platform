package com.example.ecommerce.service;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.UserRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Service class for user-related operations.
 * Implements UserDetailsService to integrate with Spring Security.
 */
@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    /**
     * Registers a new user.
     *
     * @param user The user object to register.
     * @return The saved user object.
     */
    public User registerUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    /**
     * Finds a user by their username (email).
     *
     * @param username The username (email) of the user.
     * @return The UserDetails object for the user.
     * @throws UsernameNotFoundException if the user is not found.
     */
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + username));
    }

    /**
     * Authenticates a user and generates a JWT token.
     *
     * @param email The user's email.
     * @param password The user's password.
     * @return A JWT token string.
     */
    public String authenticateAndGetToken(String email, String password) {
        // This is a simple example. In a real application, you would use
        // Spring Security's AuthenticationManager to handle authentication.
        UserDetails userDetails = loadUserByUsername(email);
        if (passwordEncoder.matches(password, userDetails.getPassword())) {
            return jwtService.generateToken(userDetails);
        }
        throw new IllegalArgumentException("Invalid password");
    }

    /**
     * Finds a user by their JWT token.
     *
     * @param token The JWT token.
     * @return The User object corresponding to the token.
     */
    public User findByToken(String token) {
        String email = jwtService.extractUsername(token);
        return userRepository.findByEmail(email).orElse(null);
    }
    public User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
    }
}



