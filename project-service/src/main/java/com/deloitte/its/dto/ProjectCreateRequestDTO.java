package com.deloitte.its.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProjectCreateRequestDTO {

    @NotBlank
    private String projectName;

    @NotNull
    private Integer projectOwnerId;

    private LocalDate startDate;

    private LocalDate endDate;
}


