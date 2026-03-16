package com.deloitte.its.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.deloitte.its.dto.IssueResponseDTO;

@FeignClient(name = "issue-service")
public interface IssueFeignClient {

    @GetMapping("/api/issues/project/{projectId}")
    List<IssueResponseDTO> getIssuesByProjectId(
            @PathVariable Integer projectId);
    
    @DeleteMapping("/api/issues/project/{projectId}")
    void deleteIssuesByProject(@PathVariable Integer projectId);
    
    
}