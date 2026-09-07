package com.lifecapsule.controller;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.lifecapsule.entity.Capsule;
import com.lifecapsule.entity.Memory;
import com.lifecapsule.service.CapsuleService;
import com.lifecapsule.service.MemoryService;

@Controller
public class MemoryController {

    @Autowired
    private CapsuleService capsuleService;

    @Autowired
    private MemoryService memoryService;


    // ==========================================
    // SHOW ADD MEMORY PAGE
    // ==========================================

    @GetMapping("/capsule/{id}/addMemory")
    public String showAddMemory(
            @PathVariable Long id,
            Model model) {

        Capsule capsule = capsuleService
                .getCapsuleById(id)
                .orElse(null);

        if (capsule == null) {
            return "redirect:/memories";
        }

        model.addAttribute("capsule", capsule);

        return "addMemory";
    }


    // ==========================================
    // SAVE MEMORY
    // ==========================================

    @PostMapping("/capsule/{id}/saveMemory")
    public String saveMemory(
            @PathVariable Long id,
            @RequestParam("title") String title,
            @RequestParam(value = "description", required = false) String description,
            @RequestParam("memoryType") String memoryType,
            @RequestParam(value = "mediaFile", required = false) MultipartFile mediaFile,
            @RequestParam(value = "mood", required = false) String mood,
            @RequestParam(value = "heartRating", required = false) Integer heartRating,
            @RequestParam(value = "music", required = false) String music,
            @RequestParam(value = "location", required = false) String location,
            @RequestParam(value = "memoryDate", required = false) String memoryDate,
            @RequestParam(value = "privateMemory", required = false) Boolean privateMemory,
            @RequestParam(value = "memoryPin", required = false) String memoryPin) {

        try {

            // ==========================================
            // FIND CAPSULE
            // ==========================================

            Capsule capsule = capsuleService
                    .getCapsuleById(id)
                    .orElse(null);

            if (capsule == null) {
                return "redirect:/memories";
            }


            // ==========================================
            // CREATE MEMORY
            // ==========================================

            Memory memory = new Memory();

            memory.setTitle(title);
            memory.setDescription(description);
            memory.setMemoryType(memoryType);
            memory.setMood(mood);
            memory.setHeartRating(heartRating);
            memory.setMusic(music);
            memory.setLocation(location);

            memory.setPrivateMemory(
                    privateMemory != null && privateMemory
            );

            memory.setMemoryPin(memoryPin);

            memory.setCapsule(capsule);


            // ==========================================
            // MEMORY DATE
            // ==========================================

            if (memoryDate != null && !memoryDate.isEmpty()) {

                memory.setMemoryDate(
                        java.time.LocalDate.parse(memoryDate)
                );
            }


            // ==========================================
            // SAVE PHOTO / VIDEO
            // ==========================================

            if (mediaFile != null && !mediaFile.isEmpty()) {

                String uploadDir =
                        "src/main/resources/static/uploads/memories/";

                Path uploadPath =
                        Paths.get(uploadDir);

                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }


                // Create unique filename

                String originalFileName =
                        mediaFile.getOriginalFilename();

                String fileName =
                        System.currentTimeMillis()
                        + "_"
                        + originalFileName;


                // Complete path

                Path filePath =
                        uploadPath.resolve(fileName);


                // Save file

                Files.copy(
                        mediaFile.getInputStream(),
                        filePath
                );


                // Save URL in database

                memory.setFilePath(
                        "/uploads/memories/" + fileName
                );
            }


            // ==========================================
            // SAVE MEMORY TO DATABASE
            // ==========================================

            memoryService.saveMemory(memory);


        } catch (IOException e) {

            e.printStackTrace();

        }


        // ==========================================
        // RETURN TO CAPSULE
        // ==========================================

        return "redirect:/capsule/" + id;
    }
}