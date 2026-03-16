package com.deloitte.its.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deloitte.its.client.IssueFeignClient;
import com.deloitte.its.dto.ProjectCreateRequestDTO;
import com.deloitte.its.dto.ProjectResponseDTO;
import com.deloitte.its.dto.ProjectUpdateRequestDTO;
import com.deloitte.its.entity.Project;
import com.deloitte.its.exception.DuplicateProjectNameException;
import com.deloitte.its.exception.ProjectNotFoundException;
import com.deloitte.its.repository.ProjectRepository;
import com.deloitte.its.service.ProjectService;

@Service
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository repository;
    private final IssueFeignClient issueFeignClient;

    public ProjectServiceImpl(ProjectRepository repository,
                              IssueFeignClient issueFeignClient) {
        this.repository = repository;
        this.issueFeignClient = issueFeignClient;
    }

    // =========================
    // CREATE PROJECT
    // =========================
    @Override
    @Transactional
    public ProjectResponseDTO create(ProjectCreateRequestDTO dto) {

        validateDates(dto.getStartDate(), dto.getEndDate());

        if (repository.existsByProjectNameIgnoreCase(dto.getProjectName())) {
            throw new DuplicateProjectNameException(
                    "Project already exists: " + dto.getProjectName());
        }

        Project project = new Project();

        project.setProjectName(dto.getProjectName());
        project.setProjectOwnerId(dto.getProjectOwnerId());
        project.setStartDate(dto.getStartDate());
        project.setEndDate(dto.getEndDate());

        Project saved = repository.save(project);

        return toResponseDTO(saved);
    }

    // =========================
    // GET ALL PROJECTS
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getAll() {

        return repository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // =========================
    // GET PROJECT BY ID
    // =========================
    @Override
    @Transactional(readOnly = true)
    public ProjectResponseDTO getById(Integer id) {

        Project project = repository.findById(id)
                .orElseThrow(() ->
                        new ProjectNotFoundException("Project not found: " + id));

        return toResponseDTO(project);
    }

    // =========================
    // GET PROJECT BY NAME
    // =========================
    @Override
    @Transactional(readOnly = true)
    public ProjectResponseDTO getByName(String projectName) {

        Project project = repository.findByProjectNameIgnoreCase(projectName)
                .orElseThrow(() ->
                        new ProjectNotFoundException("Project not found: " + projectName));

        return toResponseDTO(project);
    }

    // =========================
    // GET PROJECTS BY OWNER
    // =========================
    @Override
    @Transactional(readOnly = true)
    public List<ProjectResponseDTO> getByOwnerId(Integer ownerId) {

        return repository.findByProjectOwnerId(ownerId)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    // =========================
    // UPDATE PROJECT
    // =========================
    @Override
    @Transactional
    public ProjectResponseDTO update(Integer id, ProjectUpdateRequestDTO dto) {

        Project existing = repository.findById(id)
                .orElseThrow(() ->
                        new ProjectNotFoundException("Project not found: " + id));

        if (dto.getProjectName() != null &&
                !dto.getProjectName().equalsIgnoreCase(existing.getProjectName()) &&
                repository.existsByProjectNameIgnoreCase(dto.getProjectName())) {

            throw new DuplicateProjectNameException(
                    "Project name already exists: " + dto.getProjectName());
        }

        if (dto.getProjectName() != null)
            existing.setProjectName(dto.getProjectName());

        if (dto.getProjectOwnerId() != null)
            existing.setProjectOwnerId(dto.getProjectOwnerId());

        if (dto.getStartDate() != null)
            existing.setStartDate(dto.getStartDate());

        if (dto.getEndDate() != null)
            existing.setEndDate(dto.getEndDate());

        validateDates(existing.getStartDate(), existing.getEndDate());

        Project updated = repository.save(existing);

        return toResponseDTO(updated);
    }

    // =========================
    // DELETE PROJECT
    // =========================
    @Override
    @Transactional
    public void delete(Integer id) {

        if (!repository.existsById(id)) {
            throw new ProjectNotFoundException("Project not found: " + id);
        }

        /*
         * Interservice Communication
         * Delete all issues belonging to this project
         */
        issueFeignClient.deleteIssuesByProject(id);

        repository.deleteById(id);
    }

    // =========================
    // VALIDATION
    // =========================
    private void validateDates(LocalDate start, LocalDate end) {

        if (start != null && end != null && start.isAfter(end)) {
            throw new IllegalArgumentException(
                    "Start date must be before end date");
        }
    }

    // =========================
    // DTO MAPPING
    // =========================
    private ProjectResponseDTO toResponseDTO(Project project) {

        ProjectResponseDTO dto = new ProjectResponseDTO();

        dto.setId(project.getId());
        dto.setProjectName(project.getProjectName());
        dto.setProjectOwnerId(project.getProjectOwnerId());
        dto.setStartDate(project.getStartDate());
        dto.setEndDate(project.getEndDate());

        return dto;
    }
}