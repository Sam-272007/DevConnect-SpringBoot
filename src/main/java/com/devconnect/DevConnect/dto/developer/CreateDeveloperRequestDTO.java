package com.devconnect.DevConnect.dto.developer;

public class CreateDeveloperRequestDTO {
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private Double yearsOfExperience;
    private String gitHubUrl;
    private String linkedInUrl;
    private String city;

    private java.util.List<String> skills = new java.util.ArrayList<>();

    // -------------------------------------------------------------------------
    // Constructors
    // -------------------------------------------------------------------------

    public CreateDeveloperRequestDTO() {
        // Default constructor required by Jackson for JSON deserialization
    }

    public CreateDeveloperRequestDTO(
            String name,
            String email,
            String phoneNumber,
            String bio,
            Double yearsOfExperience,
            String gitHubUrl,
            String linkedInUrl,
            String city,
            java.util.List<String> skills) {
        this.name = name;
        this.email = email;
        this.bio = bio;
        this.yearsOfExperience = yearsOfExperience;
        this.phoneNumber = phoneNumber;
        this.gitHubUrl = gitHubUrl;
        this.linkedInUrl = linkedInUrl;
        this.city = city;
        this.skills = skills == null ? new java.util.ArrayList<>() : skills;
    }

    public CreateDeveloperRequestDTO(
            String name,
            String email,
            String phoneNumber,
            String bio,
            Double yearsOfExperience,
            String gitHubUrl,
            String linkedInUrl) {
        this(name, email, phoneNumber, bio, yearsOfExperience, gitHubUrl, linkedInUrl, null, null);
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public String getGitHubUrl() {
        return gitHubUrl;
    }

    public void setGitHubUrl(String gitHubUrl) {
        this.gitHubUrl = gitHubUrl;
    }

    public String getLinkedInUrl() {
        return linkedInUrl;
    }

    public void setLinkedInUrl(String linkedInUrl) {
        this.linkedInUrl = linkedInUrl;
    }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public java.util.List<String> getSkills() { return skills; }
    public void setSkills(java.util.List<String> skills) {
        this.skills = skills == null ? new java.util.ArrayList<>() : skills;
    }
}
