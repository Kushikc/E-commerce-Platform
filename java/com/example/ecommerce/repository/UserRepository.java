package com.example.ecommerce.repository;

import com.example.ecommerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    /**
     * Finds a User by their email address.
     * This is required for the UserDetailsService's loadUserByUsername method.
     *
     * @param email The email address to search for.
     * @return An Optional containing the User if found, otherwise empty.
     */
    Optional<User> findByEmail(String email);

    /**
     * Finds a User by their authentication token.
     * While not used in the current JWT authentication flow, this method is
     * kept as you requested and won't cause any errors.
     *
     * @param token The authentication token to search for.
     * @return An Optional containing the User if found, otherwise empty.
     */
    Optional<User> findByAuthToken(String token);
}

