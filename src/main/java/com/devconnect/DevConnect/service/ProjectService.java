package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.project.*;

import java.util.List;
public interface ProjectService {
    ProjectResponseDTO addProject(CreateProjectRequestDTO request);
    List<ProjectResponseDTO> getAllProjects();
    ProjectResponseDTO getProjectById(Long projectId);
    ProjectResponseDTO replaceProject(Long projectId, UpdateProjectRequestDTO request);
    ProjectResponseDTO patchProject(Long projectId, PatchProjectRequestDTO request);
    List<ProjectResponseDTO> getProjectsBySkill(String skill);
    List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId);
}
