package com.recruitmentmanagement.dto;

import com.recruitmentmanagement.enums.ExperienceLevel;
import com.recruitmentmanagement.enums.JobStatus;
import lombok.*;

@Getter
@Setter
public class JobRequestDto {
    private String title;
    private String description;
    private String requiredSkills;
    private ExperienceLevel experienceLevel;
    private JobStatus jobStatus;
}
