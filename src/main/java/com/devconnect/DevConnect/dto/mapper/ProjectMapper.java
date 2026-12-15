package com.devconnect.DevConnect.dto.mapper;

import com.devconnect.DevConnect.dto.project.ProjectResponseDTO;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;

public final class ProjectMapper {
    private ProjectMapper() {}

    public static ProjectResponseDTO toResponse(Project project) {
        List<Long> memberIds = project.getMembers() == null
                ? new ArrayList<>()
                : project.getMembers().stream()
                        .map(ProjectMember::getDeveloper)
                        .filter(developer -> developer != null)
                        .map(developer -> developer.getDeveloperId())
                        .collect(java.util.stream.Collectors.collectingAndThen(
                                java.util.stream.Collectors.toCollection(LinkedHashSet::new),
                                ArrayList::new));

        return new ProjectResponseDTO(
                project.getProjectId(),
                project.getTitle(),
                project.getDescription(),
                project.getStatus(),
                project.getOwner() == null ? null : project.getOwner().getDeveloperId(),
                memberIds,
                project.getCreatedAt(),
                project.getUpdatedAt());
    }
}
