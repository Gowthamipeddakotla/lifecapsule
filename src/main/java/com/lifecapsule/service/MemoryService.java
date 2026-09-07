package com.lifecapsule.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lifecapsule.entity.Capsule;
import com.lifecapsule.entity.Memory;
import com.lifecapsule.repository.MemoryRepository;

@Service
public class MemoryService {

    @Autowired
    private MemoryRepository memoryRepository;

    // Save a new memory
    public void saveMemory(Memory memory) {
        memoryRepository.save(memory);
    }

    // Get all memories belonging to a particular capsule
    public List<Memory> getMemoriesByCapsule(Capsule capsule) {
        return memoryRepository.findByCapsule(capsule);
    }

    // Get a memory by its ID
    public Memory getMemoryById(Long id) {
        return memoryRepository.findById(id).orElse(null);
    }

    // Delete a memory
    public void deleteMemory(Long id) {
        memoryRepository.deleteById(id);
    }
}