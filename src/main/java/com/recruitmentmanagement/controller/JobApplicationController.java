package com.recruitmentmanagement.controller;

import com.recruitmentmanagement.dto.JobApplicationRequestDto;
import com.recruitmentmanagement.dto.JobApplicationResponseDto;
import com.recruitmentmanagement.security.CustomUserDetails;
import com.recruitmentmanagement.service.JobApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
@Tag(name = "Job Application", description = "APIs for managing job applications and assigning candidates to jobs")
public class JobApplicationController {

    @Autowired
    private JobApplicationService jobApplicationService;

    @PostMapping("/assign")
    @PreAuthorize("hasRole('ORGADMIN')")
    @Operation(
            summary = "Assign candidate to job",
            description = "Assigns a candidate to a specific job. This action can only be performed by users with the ORGADMIN role."
    )
    public ResponseEntity<JobApplicationResponseDto> assignCandidate(
            @RequestBody JobApplicationRequestDto request,
            @AuthenticationPrincipal CustomUserDetails currentUser) {
        // Call service to handle assignment logic
        JobApplicationResponseDto newApplication = jobApplicationService.assignCandidateToJob(
                request,
                currentUser.getUserEntity().getOrganization()
        );

        // Return 201 Created with the response DTO
        return new ResponseEntity<>(newApplication, HttpStatus.CREATED);
    }
}
