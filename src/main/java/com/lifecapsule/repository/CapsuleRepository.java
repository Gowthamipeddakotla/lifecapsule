package com.lifecapsule.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifecapsule.entity.Capsule;

public interface CapsuleRepository extends JpaRepository<Capsule, Long> {

}