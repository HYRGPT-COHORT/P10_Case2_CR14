package com.deloitte.its.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProjectRequestDTO {
    private String projectName;     
    private Integer projectOwnerId; 
    private LocalDate startDate;    
    private LocalDate endDate;      
}