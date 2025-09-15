package com.on11june24.contactapi.ContactApi.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

import com.on11june24.contactapi.ContactApi.domain.Role;
import com.on11june24.contactapi.ContactApi.domain.User;

@Service
public class DataInitializationService implements CommandLineRunner {

	@Autowired
	private UserService userService;

	@Override
	public void run(String... args) throws Exception {
		// Create roles if they don't exist
		Role adminRole = userService.findRoleByName("ADMIN");
		if (adminRole == null) {
			adminRole = new Role();
			adminRole.setName("ADMIN");
			adminRole.setDescription("Administrator with full access");
			userService.saveRole(adminRole);
		}

		Role userRole = userService.findRoleByName("USER");
		if (userRole == null) {
			userRole = new Role();
			userRole.setName("USER");
			userRole.setDescription("Regular user with read-only access");
			userService.saveRole(userRole);
		}

		// Create default admin user if it doesn't exist
		if (!userService.existsByUsername("admin")) {
			User admin = new User();
			admin.setUsername("admin");
			admin.setEmail("admin@example.com");
			admin.setPassword("admin123");
			admin.setFirstName("Admin");
			admin.setLastName("User");
			admin.setEnabled(true);
			admin.setRoles(java.util.List.of(adminRole));
			userService.saveUser(admin);
			System.out.println("Default admin user created: username=admin, password=admin123");
		}
	}
}
