package com.lifecapsule.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.lifecapsule.entity.Capsule;
import com.lifecapsule.service.CapsuleService;

@Controller
public class CapsuleController {

    @Autowired
    private CapsuleService capsuleService;


    // ==============================
    // CREATE CAPSULE
    // ==============================

    @PostMapping("/createCapsule")
    public String createCapsule(
            @ModelAttribute Capsule capsule,
            @RequestParam("coverImageFile") MultipartFile file) {

        try {

            // Check whether user selected an image
            if (!file.isEmpty()) {

                // Folder where images will be stored
                String uploadDir = "src/main/resources/static/uploads/";

                Path uploadPath = Paths.get(uploadDir);

                // Create uploads folder if it doesn't exist
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                // Create a unique file name
                String fileName = System.currentTimeMillis()
                        + "_" + file.getOriginalFilename();

                // Complete file path
                Path filePath = uploadPath.resolve(fileName);

                // Save image
                Files.copy(file.getInputStream(), filePath);

                // Save image URL in database
                capsule.setCoverImage("/uploads/" + fileName);
            }

            // Save capsule in database
            capsuleService.saveCapsule(capsule);

        } catch (IOException e) {

            e.printStackTrace();
        }

        // Go to memories page
        return "redirect:/memories";
    }


    // ==============================
    // SHOW ALL CAPSULES
    // ==============================

    @GetMapping("/memories")
    public String showMemories(Model model) {

        List<Capsule> capsules = capsuleService.getAllCapsules();

        model.addAttribute("capsules", capsules);

        return "memories";
    }

    // ==============================
// OPEN ONE CAPSULE
// ==============================

@GetMapping("/capsule/{id}")
public String openCapsule(
        @PathVariable Long id,
        Model model) {

    Capsule capsule = capsuleService
            .getCapsuleById(id)
            .orElse(null);

    if (capsule == null) {

        return "redirect:/memories";

    }

    model.addAttribute("capsule", capsule);

    return "capsuleDetails";
}

}