package com.recruitmentmanagement.dto;

import com.recruitmentmanagement.enums.JobStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobDto {
    private Long id;
    private String jobTitle;
    private String description;
    private String requiredSkills;
    private String experienceLevel;
    private JobStatus jobStatus;
    private Long organizationId;
}
