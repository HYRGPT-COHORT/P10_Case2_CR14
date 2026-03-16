package com.deloitte.its.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.deloitte.its.dto.IssueResponseDTO;

@FeignClient(name = "issue-service")
public interface IssueServiceClient {

    @GetMapping("/api/issues/assignee/{assigneeId}")
    List<IssueResponseDTO> getIssuesByUserId(
            @PathVariable Integer assigneeId);

    @GetMapping("/api/issues/owner/{ownerId}")
    List<IssueResponseDTO> getIssuesByOwner(
            @PathVariable Integer ownerId);
}