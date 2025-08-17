//package com.example.ecommerce;
//
//import com.example.ecommerce.entity.User;
//import com.example.ecommerce.repository.UserRepository;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.security.crypto.password.PasswordEncoder;
//import org.springframework.stereotype.Component;
//
//@Component
//public class AdminSetup implements CommandLineRunner {
//
//    @Autowired private UserRepository userRepository;
//    @Autowired private PasswordEncoder passwordEncoder;
//
//    @Override
//    public void run(String... args) throws Exception {
//        if (userRepository.findByEmail("admin@example.com").isEmpty()) {
//            User admin = new User();
//            admin.setFullName("Admin User");
//            admin.setEmail("admin@example.com");
//            admin.setPassword(passwordEncoder.encode("Admin123")); // set password
//            admin.setRole("ADMIN"); // Important!
//            userRepository.save(admin);
//            System.out.println("Admin user created: admin@example.com / Admin123");
//        }
//    }
//}
//

package com.example.ecommerce;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSetup implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(AdminSetup.class);

    @Autowired private UserRepository userRepository;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        try {
            if (userRepository.findByEmail("admin@example.com").isEmpty()) {
                User admin = new User();
                admin.setFullName("Admin User");
                admin.setEmail("admin@example.com");
                admin.setPassword(passwordEncoder.encode("Admin123")); // set password
                admin.setRole("ADMIN"); // Important!
                userRepository.save(admin);

                logger.info("✅ Admin user created: {} / {}", "admin@example.com", "Admin123");
            } else {
                logger.info("ℹ️ Admin user already exists, skipping creation.");
            }
        } catch (Exception e) {
            logger.error("❌ Failed to create admin user", e);
        }
    }
}

