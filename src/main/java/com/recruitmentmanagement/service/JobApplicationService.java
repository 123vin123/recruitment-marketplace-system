package com.recruitmentmanagement.service;

import com.recruitmentmanagement.dto.JobApplicationRequestDto;
import com.recruitmentmanagement.dto.JobApplicationResponseDto;
import com.recruitmentmanagement.dto.OrganizationDto;
import com.recruitmentmanagement.entities.Candidate;
import com.recruitmentmanagement.entities.Job;
import com.recruitmentmanagement.entities.JobApplication;
import com.recruitmentmanagement.entities.Organization;
import com.recruitmentmanagement.enums.ApplicationStatus;
import com.recruitmentmanagement.exception.BusinessRuleException;
import com.recruitmentmanagement.exception.ResourceNotFoundException;
import com.recruitmentmanagement.repository.CandidateRepository;
import com.recruitmentmanagement.repository.JobApplicationRepository;
import com.recruitmentmanagement.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobApplicationService {

    @Autowired
    private JobApplicationRepository jobApplicationRepository;
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private OrganizationService organizationService;


    public JobApplicationResponseDto assignCandidateToJob(JobApplicationRequestDto requestDto, Organization clientOrg){
        // Validate that the job exists
        Job job = jobRepository.findById(requestDto.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job with id " + requestDto.getJobId() + " not found"));
    //Validate that the candidate exists
        Candidate candidate = candidateRepository.findById(requestDto.getCandidateId())
                .orElseThrow(() -> new ResourceNotFoundException("Candidate with id " + requestDto.getCandidateId() + " not found"));
        // here now business validation
        // check if the job belongs to the client organization making the request
        jobApplicationRepository.findByJobIdAndCandidateId(job.getId(), candidate.getId()).ifPresent(app -> {
            throw new BusinessRuleException("This candidate has already been assigned to this job.");
        });
        if(!job.getOrganization().getId().equals(clientOrg.getId())){
            throw new BusinessRuleException("Sorry this job does not belong to your organization");
        }
        // check if the candidate's organization is a registered vendor for this client.
        Long vendorOrgId = candidate.getOrganization().getId();
        boolean isVendorApproved = organizationService.isVendorOfClient(vendorOrgId, clientOrg.getId());

        if (!isVendorApproved) {
            throw new BusinessRuleException("Candidate's organization is not an approved vendor");
        }
        // after all checks , create the application
        JobApplication jobApplication = new JobApplication();
        jobApplication.setJob(job);
        jobApplication.setCandidate(candidate);
        jobApplication.setApplicationStatus(ApplicationStatus.APPLIED);
       JobApplication savedJobApplication = jobApplicationRepository.save(jobApplication);
       return JobApplicationResponseDto.fromEntity(savedJobApplication);
    }
}
