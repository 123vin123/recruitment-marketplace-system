package com.recruitmentmanagement.dto;

import com.recruitmentmanagement.entities.Candidate;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class CandidateResponseDto {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private String primarySkills;
    private BigDecimal totalExperience;
    private String currentLocation;
    private Long ownerOrganizationId;
    private String ownerOrganizationName;

    public static CandidateResponseDto fromEntity(Candidate candidate) {
        CandidateResponseDto dto = new CandidateResponseDto();
        dto.setId(candidate.getId());
        dto.setFirstName(candidate.getFirstName());
        dto.setLastName(candidate.getLastName());
        dto.setEmail(candidate.getEmail());
        dto.setPhoneNumber(candidate.getPhoneNumber());
        dto.setPrimarySkills(candidate.getPrimarySkills());
        dto.setTotalExperience(candidate.getTotalExperience());
        dto.setCurrentLocation(candidate.getCurrentLocation());

        if (candidate.getOrganization() != null) {
            dto.setOwnerOrganizationId(candidate.getOrganization().getId());
            dto.setOwnerOrganizationName(candidate.getOrganization().getCompanyName());
        }

        return dto;
    }
}
