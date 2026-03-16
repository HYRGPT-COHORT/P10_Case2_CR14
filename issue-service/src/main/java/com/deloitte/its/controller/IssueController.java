package com.deloitte.its.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.deloitte.its.dto.*;
import com.deloitte.its.service.IssueService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/issues")
public class IssueController {

    private final IssueService issueService;

    public IssueController(IssueService issueService) {
        this.issueService = issueService;
    }

    @PostMapping
    public ResponseEntity<IssueResponseDTO> createIssue(
            @Valid @RequestBody IssueCreateRequestDTO dto) {

        return ResponseEntity.ok(issueService.createIssue(dto));
    }

    @GetMapping
    public ResponseEntity<List<IssueResponseDTO>> getAllIssues() {

        return ResponseEntity.ok(issueService.getAllIssues());
    }

    @GetMapping("/{id}")
    public ResponseEntity<IssueResponseDTO> getIssueById(@PathVariable Integer id) {

        return ResponseEntity.ok(issueService.getIssueById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<IssueResponseDTO> updateIssue(
            @PathVariable Integer id,
            @RequestBody IssueUpdateRequestDTO dto) {

        return ResponseEntity.ok(issueService.updateIssue(id, dto));
    }
    
    
    @DeleteMapping("/project/{projectId}")
    public ResponseEntity<String> deleteIssuesByProject(
            @PathVariable Integer projectId) {

        issueService.deleteIssuesByProject(projectId);

        return ResponseEntity.ok(
                "All issues deleted for project " + projectId);
    }
    

    @GetMapping("/project/{projectId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByProject(
            @PathVariable Integer projectId) {

        return ResponseEntity.ok(issueService.getIssuesByProject(projectId));
    }

    @GetMapping("/owner/{ownerId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByOwner(
            @PathVariable Integer ownerId) {

        return ResponseEntity.ok(issueService.getIssuesByOwner(ownerId));
    }

    @GetMapping("/assignee/{assigneeId}")
    public ResponseEntity<List<IssueResponseDTO>> getIssuesByAssignee(
            @PathVariable Integer assigneeId) {

        return ResponseEntity.ok(issueService.getIssuesByAssignee(assigneeId));
    }
    
    
    
}




