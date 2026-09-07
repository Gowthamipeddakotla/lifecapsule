package com.lifecapsule.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifecapsule.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByEmail(String email);

}