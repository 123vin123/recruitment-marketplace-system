package com.recruitmentmanagement.dto;

import com.recruitmentmanagement.entities.Organization;
import com.recruitmentmanagement.enums.OrganizationStatus;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizationDto {
    private Long id;
    private String companyName;
    private String address;
    private String city;
    private String email;
    private String website;
    private OrganizationStatus status;

    // Helper method to convert an entity to this DTO
    public static OrganizationDto fromEntity(Organization org) {
        OrganizationDto dto = new OrganizationDto();
        dto.setId(org.getId());
        dto.setCompanyName(org.getCompanyName());
        dto.setAddress(org.getAddress());
        dto.setCity(org.getCity());
        dto.setEmail(org.getEmail());
        dto.setWebsite(org.getWebsite());
        dto.setStatus(org.getStatus());
        return dto;
    }
}