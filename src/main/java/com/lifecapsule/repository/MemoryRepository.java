package com.lifecapsule.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lifecapsule.entity.Capsule;
import com.lifecapsule.entity.Memory;

public interface MemoryRepository extends JpaRepository<Memory, Long> {

    List<Memory> findByCapsule(Capsule capsule);

}