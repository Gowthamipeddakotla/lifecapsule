package com.lifecapsule.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "memories")
public class Memory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ==============================
    // BASIC MEMORY DETAILS
    // ==============================

    private String title;

    @Column(length = 5000)
    private String description;

    // Example: PHOTO, VIDEO, AUDIO, NOTE
    private String memoryType;


    // ==============================
    // MEDIA
    // ==============================

    private String filePath;


    // ==============================
    // MOOD
    // ==============================

    private String mood;


    // ==============================
    // HEART RATING
    // ==============================

    private Integer heartRating;


    // ==============================
    // MUSIC
    // ==============================

    private String music;


    // ==============================
    // LOCATION
    // ==============================

    private String location;


    // ==============================
    // MEMORY DATE
    // ==============================

    private LocalDate memoryDate;


    // ==============================
    // PRIVATE MEMORY
    // ==============================

    private boolean privateMemory;

    private String memoryPin;


    // ==============================
    // CAPSULE RELATIONSHIP
    // ==============================

    @ManyToOne
    @JoinColumn(name = "capsule_id", nullable = false)
    private Capsule capsule;


    // ==============================
    // CONSTRUCTOR
    // ==============================

    public Memory() {
    }


    // ==============================
    // GETTERS AND SETTERS
    // ==============================

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }


    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }


    public String getMemoryType() {
        return memoryType;
    }

    public void setMemoryType(String memoryType) {
        this.memoryType = memoryType;
    }


    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }


    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }


    public Integer getHeartRating() {
        return heartRating;
    }

    public void setHeartRating(Integer heartRating) {
        this.heartRating = heartRating;
    }


    public String getMusic() {
        return music;
    }

    public void setMusic(String music) {
        this.music = music;
    }


    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }


    public LocalDate getMemoryDate() {
        return memoryDate;
    }

    public void setMemoryDate(LocalDate memoryDate) {
        this.memoryDate = memoryDate;
    }


    public boolean isPrivateMemory() {
        return privateMemory;
    }

    public void setPrivateMemory(boolean privateMemory) {
        this.privateMemory = privateMemory;
    }


    public String getMemoryPin() {
        return memoryPin;
    }

    public void setMemoryPin(String memoryPin) {
        this.memoryPin = memoryPin;
    }


    public Capsule getCapsule() {
        return capsule;
    }

    public void setCapsule(Capsule capsule) {
        this.capsule = capsule;
    }
}