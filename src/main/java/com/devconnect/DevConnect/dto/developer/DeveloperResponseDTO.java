package com.devconnect.DevConnect.dto.developer;

import java.time.LocalDateTime;
import java.util.List;

public class DeveloperResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String city;
    private String bio;
    private Double yearsOfExperience;
    private String githubUrl;
    private String linkedinUrl;
    private List<String> skills;    // Flattened from Set<Skill> — client gets names only
//    private int activeProjectCount; // Computed field — not a column in the developer table
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;


    public DeveloperResponseDTO() {}

    public DeveloperResponseDTO(Long id, String name, String email, String phoneNumber,
                                String city, String bio, Double yearsOfExperience,
                                String githubUrl, String linkedinUrl, List<String> skills,
                                LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.city = city;
        this.bio = bio;
        this.yearsOfExperience = yearsOfExperience;
        this.githubUrl = githubUrl;
        this.linkedinUrl = linkedinUrl;
        this.skills = skills;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getBio() { return bio; }
    public Double getYearsOfExperience() { return yearsOfExperience; }
    public String getGithubUrl() { return githubUrl; }
    public String getLinkedinUrl() { return linkedinUrl; }
    public String getLinkedInUrl() { return linkedinUrl; }
    public String getCity() { return city; }
    public List<String> getSkills() { return skills; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }




}
