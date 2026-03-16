package com.deloitte.its.serviceimpl;

import java.time.LocalDate;
import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.deloitte.its.dto.IssueCreateRequestDTO;
import com.deloitte.its.dto.IssueResponseDTO;
import com.deloitte.its.dto.IssueUpdateRequestDTO;
import com.deloitte.its.entity.Issue;
import com.deloitte.its.entity.IssueType;
import com.deloitte.its.entity.Priority;
import com.deloitte.its.entity.Status;
import com.deloitte.its.exception.IssueNotFoundException;
import com.deloitte.its.repository.IssueRepository;
import com.deloitte.its.service.IssueService;

@Service
public class IssueServiceImpl implements IssueService {

    private final IssueRepository issueRepository;
    private final ModelMapper mapper = new ModelMapper();

    public IssueServiceImpl(IssueRepository issueRepository) {
        this.issueRepository = issueRepository;
    }

    @Override
    @Transactional
    public IssueResponseDTO createIssue(IssueCreateRequestDTO dto) {

        Issue issue = new Issue();

        issue.setSummary(dto.getSummary());
        issue.setDescription(dto.getDescription());
        issue.setPriority(Priority.valueOf(dto.getPriority()));
        issue.setStatus(Status.valueOf(dto.getStatus()));
        issue.setAssigneeId(dto.getAssigneeId());
        issue.setProjectId(dto.getProjectId());
        issue.setCreatedBy(dto.getCreatedBy());
        issue.setCreatedOn(LocalDate.now());
        issue.setLastUpdated(LocalDate.now());
        issue.setSprint(dto.getSprint());
        issue.setStoryPoint(dto.getStoryPoint());
        issue.setTags(dto.getTags());

        if(dto.getType()!=null){
            issue.setType(IssueType.valueOf(dto.getType()));
        }

        Issue saved = issueRepository.save(issue);

        return mapper.map(saved, IssueResponseDTO.class);
    }

    @Override
    public List<IssueResponseDTO> getAllIssues() {
        return issueRepository.findAll()
                .stream()
                .map(i -> mapper.map(i, IssueResponseDTO.class))
                .toList();
    }

    @Override
    public IssueResponseDTO getIssueById(Integer id) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new IssueNotFoundException("Issue not found: " + id));

        return mapper.map(issue, IssueResponseDTO.class);
    }

    @Override
    @Transactional
    public IssueResponseDTO updateIssue(Integer id, IssueUpdateRequestDTO dto) {

        Issue issue = issueRepository.findById(id)
                .orElseThrow(() ->
                        new IssueNotFoundException("Issue not found: " + id));

        if(dto.getSummary()!=null)
            issue.setSummary(dto.getSummary());

        if(dto.getDescription()!=null)
            issue.setDescription(dto.getDescription());

        if(dto.getPriority()!=null)
            issue.setPriority(Priority.valueOf(dto.getPriority()));

        if(dto.getStatus()!=null)
            issue.setStatus(Status.valueOf(dto.getStatus()));

        if(dto.getAssigneeId()!=null)
            issue.setAssigneeId(dto.getAssigneeId());

        issue.setLastUpdated(LocalDate.now());

        Issue updated = issueRepository.save(issue);

        return mapper.map(updated, IssueResponseDTO.class);
    }

    @Override
    public List<IssueResponseDTO> getIssuesByProject(Integer projectId) {

        return issueRepository.findByProjectId(projectId)
                .stream()
                .map(i -> mapper.map(i, IssueResponseDTO.class))
                .toList();
    }

    @Override
    public List<IssueResponseDTO> getIssuesByOwner(Integer ownerId) {

        return issueRepository.findByCreatedBy(ownerId)
                .stream()
                .map(i -> mapper.map(i, IssueResponseDTO.class))
                .toList();
    }

    @Override
    public List<IssueResponseDTO> getIssuesByAssignee(Integer assigneeId) {

        return issueRepository.findByAssigneeId(assigneeId)
                .stream()
                .map(i -> mapper.map(i, IssueResponseDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public void deleteIssuesByProject(Integer projectId) {

        issueRepository.deleteByProjectId(projectId);
    }
}


