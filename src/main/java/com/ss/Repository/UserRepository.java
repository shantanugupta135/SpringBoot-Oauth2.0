package com.ss.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ss.Entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);

}
