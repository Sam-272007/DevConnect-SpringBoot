package com.devconnect.DevConnect.repository;

import com.devconnect.DevConnect.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ProjectRepository extends JpaRepository<Project, Long> {
    Optional<Project> findByTitleIgnoreCase(String title);
    boolean existsByTitleIgnoreCase(String title);
    @Query("""
            SELECT DISTINCT p FROM Project p
            LEFT JOIN p.members m
            WHERE p.owner.developerId = :developerId
               OR m.developer.developerId = :developerId
            """)
    List<Project> findByDeveloperId(@Param("developerId") Long developerId);

    @Query("""
            SELECT DISTINCT p FROM Project p
            LEFT JOIN p.owner.skills os
            LEFT JOIN p.members m
            LEFT JOIN m.developer.skills ms
            WHERE LOWER(os.name) = LOWER(:skillName)
               OR LOWER(ms.name) = LOWER(:skillName)
            """)
    List<Project> findProjectsBySkill(@Param("skillName") String skillName);
}
