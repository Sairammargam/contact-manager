package com.on11june24.contactapi.ContactApi.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.on11june24.contactapi.ContactApi.domain.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, String> {
	Optional<Role> findByName(String name);
}
