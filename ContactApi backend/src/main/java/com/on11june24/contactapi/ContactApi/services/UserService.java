package com.on11june24.contactapi.ContactApi.services;

import java.util.List;
import java.util.Optional;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.on11june24.contactapi.ContactApi.domain.Role;
import com.on11june24.contactapi.ContactApi.domain.User;
import com.on11june24.contactapi.ContactApi.repository.RoleRepository;
import com.on11june24.contactapi.ContactApi.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

	private final UserRepository userRepository;
	private final RoleRepository roleRepository;
	
	private final PasswordEncoder passwordEncoder;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		Optional<User> user = userRepository.findByUsername(username);
		if (user.isEmpty()) {
			throw new UsernameNotFoundException("User not found with username: " + username);
		}
		return user.get();
	}

	public User saveUser(User user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user);
	}

	public User findByUsername(String username) {
		return userRepository.findByUsername(username).orElse(null);
	}

	public User findByEmail(String email) {
		return userRepository.findByEmail(email).orElse(null);
	}

	public boolean existsByUsername(String username) {
		return userRepository.existsByUsername(username);
	}

	public boolean existsByEmail(String email) {
		return userRepository.existsByEmail(email);
	}

	public List<User> getAllUsers() {
		return userRepository.findAll();
	}

	public Role saveRole(Role role) {
		return roleRepository.save(role);
	}

	public Role findRoleByName(String name) {
		return roleRepository.findByName(name).orElse(null);
	}

	public void addRoleToUser(String username, String roleName) {
		User user = findByUsername(username);
		Role role = findRoleByName(roleName);
		if (user != null && role != null) {
			user.getRoles().add(role);
			userRepository.save(user);
		}
	}
}
