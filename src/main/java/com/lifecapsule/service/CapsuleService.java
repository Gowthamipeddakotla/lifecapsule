package com.lifecapsule.service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lifecapsule.entity.Capsule;
import com.lifecapsule.repository.CapsuleRepository;

@Service
public class CapsuleService {

    @Autowired
    private CapsuleRepository capsuleRepository;

    public void saveCapsule(Capsule capsule) {

        capsuleRepository.save(capsule);

    }
    public List<Capsule> getAllCapsules() {

        return capsuleRepository.findAll();

    }
    public Optional<Capsule> getCapsuleById(Long id) {

    return capsuleRepository.findById(id);

   }

}