package com.deloitte.its.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.deloitte.its.entity.Issue;

public interface IssueRepository extends JpaRepository<Issue, Integer> {

    List<Issue> findByProjectId(Integer projectId);

    List<Issue> findByAssigneeId(Integer assigneeId);

    List<Issue> findByCreatedBy(Integer ownerId);

    void deleteByProjectId(Integer projectId);
}