package com.deloitte.its.service;

import java.util.List;

import com.deloitte.its.dto.IssueCreateRequestDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.IssueUpdateRequestDTO;

public interface IssueService {

    IssueResponseDTO createIssue(IssueCreateRequestDTO dto);

    List<IssueResponseDTO> getAllIssues();

    IssueResponseDTO getIssueById(Integer id);

    IssueResponseDTO updateIssue(Integer id, IssueUpdateRequestDTO dto);

    List<IssueResponseDTO> getIssuesByProject(Integer projectId);

    List<IssueResponseDTO> getIssuesByOwner(Integer ownerId);

    List<IssueResponseDTO> getIssuesByAssignee(Integer assigneeId);

    void deleteIssuesByProject(Integer projectId);
}


