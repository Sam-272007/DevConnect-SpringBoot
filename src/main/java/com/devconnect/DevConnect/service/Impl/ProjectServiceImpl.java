package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.project.*;
import com.devconnect.DevConnect.dto.mapper.ProjectMapper;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.ProjectMember;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.service.ProjectService;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class ProjectServiceImpl implements ProjectService {
    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;

    public ProjectServiceImpl(ProjectRepository projectRepository, DeveloperRepository developerRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
    }

    @Override
    @Transactional
    public ProjectResponseDTO addProject(CreateProjectRequestDTO request) {
        Developer owner = findDeveloper(request.getOwnerId());
        if (titleExists(request.getTitle(), null)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A project with that title already exists");
        }
        Project project = new Project();
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setStatus(request.getStatus());
        project.setOwner(owner);
        applyMembers(project, request.getMemberIds());
        return ProjectMapper.toResponse(projectRepository.save(project));
    }

    @Override
    public List<ProjectResponseDTO> getAllProjects() {
        return projectRepository.findAll().stream().map(ProjectMapper::toResponse).toList();
    }

    @Override
    public ProjectResponseDTO getProjectById(Long projectId) {
        return projectRepository.findById(projectId)
                .map(ProjectMapper::toResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found: " + projectId));
    }

    @Override
    @Transactional
    public ProjectResponseDTO replaceProject(Long projectId, UpdateProjectRequestDTO request) {
        Optional<Project> existing = projectRepository.findById(projectId);
        if (existing.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Project not found: " + projectId);
        }
        Developer owner = findDeveloper(request.getOwnerId());
        if (titleExists(request.getTitle(), projectId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A project with that title already exists");
        }
        Project project = existing.get();
        project.setTitle(request.getTitle());
        project.setDescription(request.getDescription());
        project.setStatus(request.getStatus());
        project.setOwner(owner);
        applyMembers(project, request.getMemberIds());
        return ProjectMapper.toResponse(projectRepository.save(project));
    }

    @Override
    @Transactional
    public ProjectResponseDTO patchProject(Long projectId, PatchProjectRequestDTO request) {
        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Project not found: " + projectId));

        if (request.getTitle() != null) {
            if (titleExists(request.getTitle(), projectId)) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT, "A project with that title already exists");
            }
            project.setTitle(request.getTitle());
        }
        if (request.getDescription() != null) project.setDescription(request.getDescription());
        if (request.getStatus() != null) project.setStatus(request.getStatus());
        if (request.getOwnerId() != null) project.setOwner(findDeveloper(request.getOwnerId()));
        if (request.getMemberIds() != null) applyMembers(project, request.getMemberIds());

        return ProjectMapper.toResponse(projectRepository.save(project));
    }

    @Override
    public List<ProjectResponseDTO> getProjectsBySkill(String skill) {
        return projectRepository.findProjectsBySkill(skill).stream()
                .map(ProjectMapper::toResponse)
                .toList();
    }

    @Override
    public List<ProjectResponseDTO> getProjectsByDeveloperId(Long developerId) {
        if (developerRepository.findById(developerId).isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Developer not found: " + developerId);
        }
        return projectRepository.findByDeveloperId(developerId).stream()
                .map(ProjectMapper::toResponse)
                .toList();
    }

    private void applyMembers(Project project, List<Long> memberIds) {
        project.getMembers().clear();
        if (memberIds == null) return;
        Set<Long> ids = new LinkedHashSet<>(memberIds);
        for (Long memberId : ids) {
            Developer developer = findDeveloper(memberId);
            ProjectMember member = new ProjectMember();
            member.setProject(project);
            member.setDeveloper(developer);
            project.getMembers().add(member);
        }
    }

    private Developer findDeveloper(Long developerId) {
        if (developerId == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Developer not found");
        }
        return developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Developer not found: " + developerId));
    }

    private boolean titleExists(String title, Long excludedId) {
        if (title == null) return false;
        Optional<Project> match = projectRepository.findByTitleIgnoreCase(title);
        return match.isPresent()
                && (excludedId == null || !match.get().getProjectId().equals(excludedId));
    }
}
