package com.sunilbook.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sunilbook.entities.User;

public interface UserRepository extends JpaRepository <User, Long> {

	User findByUsername(String username);

	User findByEmail(String email);

}
