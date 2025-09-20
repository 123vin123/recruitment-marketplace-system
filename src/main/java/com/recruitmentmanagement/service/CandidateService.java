package com.recruitmentmanagement.service;

import com.recruitmentmanagement.dto.CandidateResponseDto;
import com.recruitmentmanagement.entities.Candidate;
import com.recruitmentmanagement.entities.Organization;
import com.recruitmentmanagement.repository.CandidateRepository;
import com.recruitmentmanagement.exception.ResourceNotFoundException;
import com.recruitmentmanagement.exception.ApplicationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    public List<CandidateResponseDto> getVisibleCandidates(Organization organization) {
        // Validate that the organization is provided and has a valid ID
        if (organization == null || organization.getId() == null) {
            throw new ResourceNotFoundException("Organization not found or invalid.");
        }

        try {
            // Fetch candidates from the repository using org ID

            List<Candidate> candidates = candidateRepository.findVisibleCandidates(organization.getId());
            //  Convert each Candidate entity into a CandidateResponseDto
            // Using Java Streams + method reference for cleaner transformation
            return candidates.stream()
                    .map(CandidateResponseDto::fromEntity)
                    .collect(Collectors.toList());

        } catch (Exception ex) {
            //  Wrap any unexpected exceptions into a custom ApplicationException
            throw new ApplicationException("Failed to fetch visible candidates: " + ex.getMessage(), ex);
        }
    }
}
