package com.deloitte.its.controller;

import com.deloitte.its.client.IssueFeignClient;
import com.deloitte.its.dto.*;
import com.deloitte.its.service.ProjectService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;
    private final IssueFeignClient issueFeignClient;

    public ProjectController(ProjectService projectService,
                             IssueFeignClient issueFeignClient) {

        this.projectService = projectService;
        this.issueFeignClient = issueFeignClient;
    }

    @PostMapping
    public ResponseEntity<ProjectResponseDTO> createProject(
            @RequestBody ProjectCreateRequestDTO dto){

        return ResponseEntity.ok(projectService.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponseDTO>> getAllProjects(){

        return ResponseEntity.ok(projectService.getAll());
    }

    @GetMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> getProjectById(
            @PathVariable Integer projectId){

        return ResponseEntity.ok(projectService.getById(projectId));
    }

    @PutMapping("/{projectId}")
    public ResponseEntity<ProjectResponseDTO> updateProject(
            @PathVariable Integer projectId,
            @RequestBody ProjectUpdateRequestDTO dto){

        return ResponseEntity.ok(projectService.update(projectId, dto));
    }

    @DeleteMapping("/{projectId}")
    public ResponseEntity<String> deleteProject(
            @PathVariable Integer projectId){

        projectService.delete(projectId);
        return ResponseEntity.ok("Project deleted successfully");
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<ProjectResponseDTO>> getProjectsByOwner(
            @PathVariable Integer ownerId){

        return ResponseEntity.ok(projectService.getByOwnerId(ownerId));
    }

    // =========================
    // INTERSERVICE
    // =========================

    @GetMapping("/{projectId}/issues")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProject(
            @PathVariable Integer projectId){

        return ResponseEntity.ok(
                issueFeignClient.getIssuesByProjectId(projectId));
    }
    
    
    
}