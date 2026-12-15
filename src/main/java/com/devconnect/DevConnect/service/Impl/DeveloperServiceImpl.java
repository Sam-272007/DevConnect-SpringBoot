package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.developer.CreateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.DeveloperResponseDTO;
import com.devconnect.DevConnect.dto.developer.PatchDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.developer.UpdateDeveloperRequestDTO;
import com.devconnect.DevConnect.dto.mapper.DeveloperMapper;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.*;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }


    @Override
    @Transactional
    public List<DeveloperResponseDTO> getAllDevelopers() {
        return developerRepository.findAll().stream().map(DeveloperMapper::toResponse).toList();
    }

    @Override
    @Transactional
    public DeveloperResponseDTO getDeveloperByID(Long developerId) {
        return developerRepository.findById(developerId)
                .map(DeveloperMapper::toResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Developer not found: " + developerId));
    }

    @Override
    public List<DeveloperResponseDTO> getDevelopersBySkill(String skill) {
        return developerRepository.findDevelopersBySkill(skill).stream()
                .map(DeveloperMapper::toResponse)
                .toList();
    }

    @Override
    public DeveloperResponseDTO addDeveloper(CreateDeveloperRequestDTO requestDTO) {
        if (developerRepository.existsByEmailIgnoreCase(requestDTO.getEmail())
                || developerRepository.existsByPhoneNumber(requestDTO.getPhoneNumber())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A developer with that email or phone number already exists");
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(requestDTO.getName());
        newDeveloper.setEmail(requestDTO.getEmail());
        newDeveloper.setPhoneNumber(requestDTO.getPhoneNumber());
        newDeveloper.setBio(requestDTO.getBio());
        newDeveloper.setYearsOfExperience(requestDTO.getYearsOfExperience());
        newDeveloper.setCity(requestDTO.getCity());
        newDeveloper.setLinkedInURL(requestDTO.getLinkedInUrl());
        newDeveloper.setGithubInURL(requestDTO.getGitHubUrl());
        newDeveloper.setSkills(resolveSkills(requestDTO.getSkills()));


        Developer savedDeveloper = developerRepository.save(newDeveloper);

        return DeveloperMapper.toResponse(savedDeveloper);

    }

    @Override
    public DeveloperResponseDTO replaceDeveloper(Long developerId, UpdateDeveloperRequestDTO request) {
        Optional<Developer> existing = developerRepository.findById(developerId);
        if (existing.isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Developer not found: " + developerId);
        }
        Developer developer = existing.get();
        if (duplicateExists(request.getEmail(), request.getPhoneNumber(),
                request.getLinkedInUrl(), request.getGitHubUrl(), developerId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A developer with those unique fields already exists");
        }
        developer.setName(request.getName());
        developer.setEmail(request.getEmail());
        developer.setPhoneNumber(request.getPhoneNumber());
        developer.setBio(request.getBio());
        developer.setCity(request.getCity());
        developer.setLinkedInURL(request.getLinkedInUrl());
        developer.setGithubInURL(request.getGitHubUrl());
        developer.setYearsOfExperience(request.getYearsOfExperience());
        developer.setSkills(resolveSkills(request.getSkills()));
        return DeveloperMapper.toResponse(developerRepository.save(developer));
    }

    @Override
    @Transactional
    public DeveloperResponseDTO patchDeveloper(Long developerId, PatchDeveloperRequestDTO request) {
        Developer developer = developerRepository.findById(developerId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Developer not found: " + developerId));

        if (request.getName() != null) developer.setName(request.getName());
        if (request.getEmail() != null) developer.setEmail(request.getEmail());
        if (request.getPhoneNumber() != null) developer.setPhoneNumber(request.getPhoneNumber());
        if (request.getBio() != null) developer.setBio(request.getBio());
        if (request.getCity() != null) developer.setCity(request.getCity());
        if (request.getLinkedInUrl() != null) developer.setLinkedInURL(request.getLinkedInUrl());
        if (request.getGitHubUrl() != null) developer.setGithubInURL(request.getGitHubUrl());
        if (request.getYearsOfExperience() != null) {
            developer.setYearsOfExperience(request.getYearsOfExperience());
        }
        if (request.getSkills() != null) developer.setSkills(resolveSkills(request.getSkills()));

        if (duplicateExists(developer.getEmail(), developer.getPhoneNumber(),
                developer.getLinkedInURL(), developer.getGithubInURL(), developerId)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "A developer with those unique fields already exists");
        }

        return DeveloperMapper.toResponse(developerRepository.save(developer));
    }

    private boolean duplicateExists(String email, String phoneNumber, String linkedInUrl,
                                    String githubUrl, Long excludedId) {
        Optional<Developer> emailMatch = email == null
                ? Optional.empty()
                : developerRepository.findByEmailIgnoreCase(email);
        if (emailMatch.isPresent() && !emailMatch.get().getDeveloperId().equals(excludedId)) return true;

        Optional<Developer> phoneMatch = phoneNumber == null
                ? Optional.empty()
                : developerRepository.findByPhoneNumber(phoneNumber);
        if (phoneMatch.isPresent() && !phoneMatch.get().getDeveloperId().equals(excludedId)) return true;

        Optional<Developer> linkedInMatch = linkedInUrl == null
                ? Optional.empty()
                : developerRepository.findByLinkedInURLIgnoreCase(linkedInUrl);
        if (linkedInMatch.isPresent() && !linkedInMatch.get().getDeveloperId().equals(excludedId)) return true;

        Optional<Developer> githubMatch = githubUrl == null
                ? Optional.empty()
                : developerRepository.findByGithubInURLIgnoreCase(githubUrl);
        return githubMatch.isPresent() && !githubMatch.get().getDeveloperId().equals(excludedId);
    }

    private List<Skill> resolveSkills(List<String> names) {
        if (names == null) return new ArrayList<>();
        Map<String, Skill> resolvedByName = new LinkedHashMap<>();
        for (String name : names) {
            if (name == null || name.isBlank()) continue;
            String normalized = name.trim();
            String key = normalized.toLowerCase(Locale.ROOT);
            resolvedByName.computeIfAbsent(key, ignored -> skillRepository.findByNameIgnoreCase(normalized).orElseGet(() -> {
                Skill skill = new Skill(normalized, "General");
                return skillRepository.save(skill);
            }));
        }
        return new ArrayList<>(resolvedByName.values());
    }
}
