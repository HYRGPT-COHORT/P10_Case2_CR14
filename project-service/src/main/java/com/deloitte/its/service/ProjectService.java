package com.deloitte.its.service;

import java.util.List;

import com.deloitte.its.dto.*;

public interface ProjectService {

    ProjectResponseDTO create(ProjectCreateRequestDTO dto);

    List<ProjectResponseDTO> getAll();

    ProjectResponseDTO getById(Integer projectId);

    ProjectResponseDTO update(Integer projectId, ProjectUpdateRequestDTO dto);

    void delete(Integer projectId);

    List<ProjectResponseDTO> getByOwnerId(Integer ownerId);

    ProjectResponseDTO getByName(String projectName);
}


