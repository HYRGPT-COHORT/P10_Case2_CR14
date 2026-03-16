package com.deloitte.its.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class IssueResponseDTO {

    private Integer id;

    private String summary;

    private String description;

    private String priority;

    private String status;

    private Integer assigneeId;

    private Integer projectId;

    private Integer createdBy;

    private LocalDate createdOn;

    private LocalDate lastUpdated;

    private String sprint;

    private Integer storyPoint;

    private String tags;

    private String type;
}


