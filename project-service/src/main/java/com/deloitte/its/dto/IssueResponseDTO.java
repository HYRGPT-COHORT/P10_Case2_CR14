package com.deloitte.its.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class IssueResponseDTO {
    private Integer id;
    private Integer projectId;
    private String summary;
    private String description;
    private String priority;
    private Integer assigneeId;
    private String status;
    private LocalDate createdDate;
    private LocalDate lastUpdatedDate;
}