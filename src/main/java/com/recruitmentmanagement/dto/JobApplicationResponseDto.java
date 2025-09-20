package com.recruitmentmanagement.dto;

import com.recruitmentmanagement.entities.JobApplication;
import com.recruitmentmanagement.enums.ApplicationStatus;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class JobApplicationResponseDto {
    private Long id;
    private ApplicationStatus status;
    private LocalDateTime applicationDate;
    private JobDto jobDto;
    private SimpleCandidateDto simpleCandidateDto;

    public static JobApplicationResponseDto fromEntity(JobApplication application){
        JobApplicationResponseDto dto = new JobApplicationResponseDto();
        dto.setId(application.getId());
        dto.setStatus(application.getApplicationStatus());

        JobDto jobDto = new JobDto();
        jobDto.setId(application.getJob().getId());
        jobDto.setJobTitle(application.getJob().getTitle());
        jobDto.setJobStatus(application.getJob().getStatus());
        dto.setJobDto(jobDto);

        SimpleCandidateDto candidateDto = new SimpleCandidateDto();
        candidateDto.setId(application.getCandidate().getId());
        candidateDto.setFirstName(application.getCandidate().getFirstName());
        candidateDto.setLastName(application.getCandidate().getLastName());
        candidateDto.setEmail(application.getCandidate().getEmail());
        dto.setSimpleCandidateDto(candidateDto);
        return dto;
    }
}
