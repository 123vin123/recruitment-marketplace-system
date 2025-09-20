package com.recruitmentmanagement.service;

import com.recruitmentmanagement.dto.JobRequestDto;
import com.recruitmentmanagement.dto.JobResponseDto;
import com.recruitmentmanagement.entities.Job;
import com.recruitmentmanagement.entities.Organization;
import com.recruitmentmanagement.enums.JobStatus;
import com.recruitmentmanagement.exception.AccessDeniedException;
import com.recruitmentmanagement.exception.ResourceNotFoundException;
import com.recruitmentmanagement.repository.JobRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobService {
    @Autowired
    private JobRepository jobRepository;
    @Transactional
    public JobResponseDto createJob(JobRequestDto request , Organization organization) {
        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setRequiredSkills(request.getRequiredSkills());
        job.setExperienceLevel(request.getExperienceLevel());
        job.setOrganization(organization);
        job.setStatus(request.getJobStatus() != null ? request.getJobStatus() : JobStatus.OPEN);
        Job savedJob = jobRepository.save(job);
        // convert the saved entity to a DTO before returning
        return JobResponseDto.fromEntity(savedJob);
    }
    public JobResponseDto getJobById(Long jobId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));
        return JobResponseDto.fromEntity(job);
    }

    public List<Job> getJobsByOrganization(Long organizationId){
        List<Job> jobs = jobRepository.findByOrganization_Id(organizationId);
        if (jobs == null || jobs.isEmpty()) {
            throw new ResourceNotFoundException("No jobs found for organization with ID: " + organizationId);
        }
        return jobs;

    }
    @Transactional
    public JobResponseDto updateJob(Long jobId, JobRequestDto jobRequestDto, Organization organization) {
        //  Fetch the raw Job entity directly from the repository
        Job existingJob = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        //  The security check remains the same
        if (!existingJob.getOrganization().getId().equals(organization.getId())) {
            throw new AccessDeniedException("You do not have permission to update this job.");
        }

        //  Update the entity's fields from the request DTO
        existingJob.setTitle(jobRequestDto.getTitle());
        existingJob.setDescription(jobRequestDto.getDescription());
        existingJob.setRequiredSkills(jobRequestDto.getRequiredSkills());
        existingJob.setExperienceLevel(jobRequestDto.getExperienceLevel());
        existingJob.setStatus(jobRequestDto.getJobStatus());

        //  Save the updated entity
        Job updatedJob = jobRepository.save(existingJob);

        //  Convert the final entity to a DTO before returning
        return JobResponseDto.fromEntity(updatedJob);
    }

    @Transactional
    public void deleteJob(Long jobId, Organization organization) {
        // 1. Fetch the actual Job entity from the repository, not the DTO.
        Job existingJob = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + jobId));

        // 2. Perform the security check on the fetched entity.
        if (!existingJob.getOrganization().getId().equals(organization.getId())) {
            throw new AccessDeniedException("You do not have permission to delete this job.");
        }

        // 3. Delete the entity itself.
        jobRepository.delete(existingJob);
    }
}
