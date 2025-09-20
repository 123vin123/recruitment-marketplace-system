package com.recruitmentmanagement.controller;

import com.recruitmentmanagement.dto.JobRequestDto;
import com.recruitmentmanagement.dto.JobResponseDto;
import com.recruitmentmanagement.entities.Job;
import com.recruitmentmanagement.security.CustomUserDetails;
import com.recruitmentmanagement.service.JobService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/jobs")
@Tag(name = "Jobs", description = "APIs for creating, retrieving, updating, and deleting jobs")
public class JobController {

    @Autowired
    private JobService jobService;

    @PostMapping
    @PreAuthorize("hasRole('ORGADMIN')")
    @Operation(summary = "Create a new job", description = "Creates a new job under the authenticated ORGADMIN's organization")
    public ResponseEntity<JobResponseDto> createJob(
            @RequestBody JobRequestDto request,
            @AuthenticationPrincipal CustomUserDetails currentUser) {

        JobResponseDto createdJob = jobService.createJob(request, currentUser.getUserEntity().getOrganization());
        return new ResponseEntity<>(createdJob, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get job by ID", description = "Fetches job details by its unique identifier")
    public ResponseEntity<JobResponseDto> getJobById(@PathVariable Long id) {
        JobResponseDto job = jobService.getJobById(id);
        return ResponseEntity.ok(job);
    }

    @GetMapping("/organization/{orgId}")
    @Operation(summary = "Get all jobs for an organization", description = "Returns a list of all jobs associated with a given organization ID")
    public ResponseEntity<List<Job>> getJobsByOrganizationId(@PathVariable Long orgId) {
        List<Job> jobs = jobService.getJobsByOrganization(orgId);
        return ResponseEntity.ok(jobs);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ORGADMIN')")
    @Operation(summary = "Update a job", description = "Updates an existing job under the ORGADMIN's organization")
    public ResponseEntity<JobResponseDto> updateJob(
            @PathVariable Long id,
            @RequestBody JobRequestDto jobRequestDto,
            @AuthenticationPrincipal CustomUserDetails currentUser) {

        JobResponseDto updatedJob = jobService.updateJob(id, jobRequestDto, currentUser.getUserEntity().getOrganization());
        return ResponseEntity.ok(updatedJob);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ORGADMIN')")
    @Operation(summary = "Delete a job", description = "Deletes a job by ID under the ORGADMIN's organization")
    public ResponseEntity<Void> deleteJob(
            @PathVariable Long id,
            @AuthenticationPrincipal CustomUserDetails currentUser) {

        jobService.deleteJob(id, currentUser.getUserEntity().getOrganization());
        return ResponseEntity.noContent().build();
    }
}
