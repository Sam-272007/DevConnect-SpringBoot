package com.devconnect.DevConnect.dto.project;

import com.devconnect.DevConnect.model.ProjectStatus;

import java.time.LocalDateTime;
import java.util.List;

public class ProjectResponseDTO {
    private Long id;
    private String title;
    private String description;
    private ProjectStatus status;
    private Long ownerId;
    private List<Long> memberIds;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public ProjectResponseDTO() {}

    public ProjectResponseDTO(Long id, String title, String description, ProjectStatus status,
                              Long ownerId, List<Long> memberIds,
                              LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.ownerId = ownerId;
        this.memberIds = memberIds;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public ProjectStatus getStatus() { return status; }
    public Long getOwnerId() { return ownerId; }
    public List<Long> getMemberIds() { return memberIds; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public LocalDateTime getUpdatedAt() { return updatedAt; }
}
