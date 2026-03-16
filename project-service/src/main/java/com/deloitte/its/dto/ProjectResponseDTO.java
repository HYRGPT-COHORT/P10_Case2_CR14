package com.deloitte.its.dto;

import java.time.LocalDate;

import lombok.Data;

@Data
public class ProjectResponseDTO {

    private Integer id;
    private String projectName;
    private Integer projectOwnerId;
    private LocalDate startDate;
    private LocalDate endDate;
}
