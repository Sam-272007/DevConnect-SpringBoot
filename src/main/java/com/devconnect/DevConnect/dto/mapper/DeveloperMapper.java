package com.devconnect.DevConnect.dto.mapper;

import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;

import java.util.ArrayList;
import java.util.List;

public final class DeveloperMapper {
    private DeveloperMapper() {}

    public static DeveloperResponseDTO toResponse(Developer developer) {
        List<String> skills = developer.getSkills() == null
                ? new ArrayList<>()
                : developer.getSkills().stream()
                        .map(Skill::getName)
                        .distinct()
                        .sorted()
                        .toList();

        return new DeveloperResponseDTO(
                developer.getDeveloperId(),
                developer.getName(),
                developer.getEmail(),
                developer.getPhoneNumber(),
                developer.getCity(),
                developer.getBio(),
                developer.getYearsOfExperience(),
                developer.getGithubInURL(),
                developer.getLinkedInURL(),
                skills,
                developer.getCreatedAt(),
                developer.getUpdatedAt());
    }
}
