// Create a new file in your /dto package
package com.recruitmentmanagement.dto;

import com.recruitmentmanagement.entities.Job;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class JobResponseDto {
    private Long id;
    private String title;
    private String description;
    private String requiredSkills;
    private String experienceLevel;
    private String status;
    private LocalDateTime creationTimestamp;
    private OrganizationInfo organization;

    // A simple inner class for basic organization info
    @Getter
    @Setter
    public static class OrganizationInfo {
        private Long id;
        private String companyName;
    }

    // A helper method to convert a Job entity to this DTO
    public static JobResponseDto fromEntity(Job job) {
        JobResponseDto dto = new JobResponseDto();
        dto.setId(job.getId());
        dto.setTitle(job.getTitle());
        dto.setDescription(job.getDescription());
        dto.setRequiredSkills(job.getRequiredSkills());
        dto.setExperienceLevel(job.getExperienceLevel().name());
        dto.setStatus(job.getStatus().name());
        dto.setCreationTimestamp(job.getCreationTimestamp());

        OrganizationInfo orgInfo = new OrganizationInfo();
        orgInfo.setId(job.getOrganization().getId());
        orgInfo.setCompanyName(job.getOrganization().getCompanyName());
        dto.setOrganization(orgInfo);
        return dto;
    }
}