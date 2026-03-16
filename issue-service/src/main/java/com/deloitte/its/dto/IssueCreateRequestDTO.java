package com.deloitte.its.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class IssueCreateRequestDTO {

    @NotBlank(message = "Summary is required")
    @Size(max = 255)
    private String summary;

    @Size(max = 255)
    private String description;

    @NotNull(message = "Priority is required")
    private String priority;

    @NotNull(message = "Status is required")
    private String status;

    private Integer assigneeId;

    @NotNull(message = "Project ID is required")
    private Integer projectId;

    @NotNull(message = "CreatedBy is required")
    private Integer createdBy;

    private LocalDate createdOn;

    private String sprint;

    @Min(0)
    private Integer storyPoint;

    private String tags;

    private String type;
}

