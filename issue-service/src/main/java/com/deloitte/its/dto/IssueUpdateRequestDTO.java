package com.deloitte.its.dto;

import lombok.Data;

@Data
public class IssueUpdateRequestDTO {

    private String summary;

    private String description;

    private String priority;

    private String status;

    private Integer assigneeId;

    private String sprint;

    private Integer storyPoint;

    private String tags;

    private String type;
}

