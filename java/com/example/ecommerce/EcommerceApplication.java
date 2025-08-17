//package com.example.ecommerce;
//
//import com.example.ecommerce.entity.User;
//import com.example.ecommerce.service.UserService;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.context.annotation.Bean;
//import org.springframework.security.core.userdetails.UsernameNotFoundException;
//import org.springframework.context.annotation.ComponentScan;
//
//@SpringBootApplication
//@ComponentScan(basePackages = "com.example.ecommerce")
//public class EcommerceApplication {
//
//	public static void main(String[] args) {
//		SpringApplication.run(EcommerceApplication.class, args);
//	}
//
//	/**
//	 * A CommandLineRunner to seed an initial admin user if one does not exist.
//	 * This bean runs once when the application starts.
//	 */
//	@Bean
//	CommandLineRunner init(UserService userService) {
//		return args -> {
//			try {
//				// Try to load the admin user. If the user doesn't exist, it will throw an exception.
//				userService.loadUserByUsername("admin@example.com");
//			} catch (UsernameNotFoundException e) {
//				// If the admin user is not found, create a new one.
//				User adminUser = new User();
//				adminUser.setEmail("admin@example.com");
//				adminUser.setPassword("Admin@123");
//				adminUser.setFullName("Admin");
//				// *** THE FIX: SET THE ROLE TO ADMIN ***
//				adminUser.setRole("ADMIN");
//
//				// Register the new admin user
//				userService.registerUser(adminUser);
//
//				System.out.println("Seeded admin: admin@example.com / Admin@123");
//			}
//		};
//	}
//}



package com.example.ecommerce;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.ecommerce")
public class EcommerceApplication {

	public static void main(String[] args) {
		SpringApplication.run(EcommerceApplication.class, args);
	}

	/**
	 * A CommandLineRunner to seed an initial admin user if one does not exist.
	 * This bean runs once when the application starts.
	 */
	@Bean
	CommandLineRunner init(UserService userService) {
		return args -> {
			try {
				// Try to load the admin user. If the user doesn't exist, it will throw an exception.
				userService.loadUserByUsername("admin@example.com");
			} catch (UsernameNotFoundException e) {
				// If the admin user is not found, create a new one.
				User adminUser = new User();
				adminUser.setEmail("admin@example.com");
				adminUser.setPassword("Admin@123");
				adminUser.setFullName("Admin");
				// *** THE FIX: SET THE ROLE TO ADMIN ***
				adminUser.setRole("ADMIN");

				// Register the new admin user
				userService.registerUser(adminUser);

				System.out.println("Seeded admin: admin@example.com / Admin@123");
			}
		};
	}
}



