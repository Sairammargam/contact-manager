package com.on11june24.contactapi.ContactApi.controllers;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.on11june24.contactapi.ContactApi.domain.Role;
import com.on11june24.contactapi.ContactApi.domain.User;
import com.on11june24.contactapi.ContactApi.dto.AuthResponse;
import com.on11june24.contactapi.ContactApi.dto.LoginRequest;
import com.on11june24.contactapi.ContactApi.dto.RegisterRequest;
import com.on11june24.contactapi.ContactApi.services.UserService;
import com.on11june24.contactapi.ContactApi.util.JwtUtil;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final AuthenticationManager authenticationManager;
	private final UserService userService;
	private final JwtUtil jwtUtil;

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
		try {
			Authentication authentication = authenticationManager.authenticate(
					new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword()));

			SecurityContextHolder.getContext().setAuthentication(authentication);
			String jwt = jwtUtil.generateToken((User) authentication.getPrincipal());
			User user = (User) authentication.getPrincipal();

			AuthResponse authResponse = new AuthResponse();
			authResponse.setToken(jwt);
			authResponse.setUsername(user.getUsername());
			authResponse.setEmail(user.getEmail());
			authResponse.setRole(user.getRoles().get(0).getName());

			return ResponseEntity.ok(authResponse);
		} catch (Exception e) {
			Map<String, String> error = new HashMap<>();
			error.put("error", "Invalid username or password");
			return ResponseEntity.badRequest().body(error);
		}
	}

	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequest registerRequest) {
		try {
			if (userService.existsByUsername(registerRequest.getUsername())) {
				Map<String, String> error = new HashMap<>();
				error.put("error", "Username is already taken");
				return ResponseEntity.badRequest().body(error);
			}

			if (userService.existsByEmail(registerRequest.getEmail())) {
				Map<String, String> error = new HashMap<>();
				error.put("error", "Email is already in use");
				return ResponseEntity.badRequest().body(error);
			}

			User user = new User();
			user.setUsername(registerRequest.getUsername());
			user.setEmail(registerRequest.getEmail());
			user.setPassword(registerRequest.getPassword());
			user.setFirstName(registerRequest.getFirstName());
			user.setLastName(registerRequest.getLastName());
			user.setEnabled(true);

			// Assign USER role by default
			Role userRole = userService.findRoleByName("USER");
			if (userRole == null) {
				userRole = new Role();
				userRole.setName("USER");
				userRole.setDescription("Regular user with read-only access");
				userService.saveRole(userRole);
			}
			user.setRoles(java.util.List.of(userRole));

			User savedUser = userService.saveUser(user);

			AuthResponse authResponse = new AuthResponse();
			authResponse.setUsername(savedUser.getUsername());
			authResponse.setEmail(savedUser.getEmail());
			authResponse.setRole("USER");

			return ResponseEntity.ok(authResponse);
		} catch (Exception e) {
			Map<String, String> error = new HashMap<>();
			error.put("error", "Registration failed: " + e.getMessage());
			return ResponseEntity.badRequest().body(error);
		}
	}
}
