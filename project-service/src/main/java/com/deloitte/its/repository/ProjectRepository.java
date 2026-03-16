package com.deloitte.its.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.its.entity.Project;

public interface ProjectRepository extends JpaRepository<Project, Integer> {

    List<Project> findByProjectOwnerId(Integer ownerId);

    Optional<Project> findByProjectNameIgnoreCase(String projectName);

    boolean existsByProjectNameIgnoreCase(String projectName);
}

