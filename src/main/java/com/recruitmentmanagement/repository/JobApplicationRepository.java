package com.recruitmentmanagement.repository;

import com.recruitmentmanagement.entities.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
    // Check if a candidate has already applied for a specific job
    Optional<JobApplication> findByJobIdAndCandidateId(Long jobId, Long candidateId);
}
