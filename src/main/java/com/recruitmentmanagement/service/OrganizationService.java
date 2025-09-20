package com.recruitmentmanagement.service;

import com.recruitmentmanagement.dto.OrganizationDto;
import com.recruitmentmanagement.entities.Organization;
import com.recruitmentmanagement.entities.VendorClient;
import com.recruitmentmanagement.exception.ResourceNotFoundException;
import com.recruitmentmanagement.repository.OrganizationRepository;
import com.recruitmentmanagement.repository.VendorClientRepository;
import com.recruitmentmanagement.repository.specification.OrganizationSpecification;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrganizationService {

    @Autowired
    private OrganizationRepository organizationRepository;
    @Autowired
    private VendorClientRepository vendorClientRepository;

     // method to assign vendor to the client
    public Organization assignVendorToClient(Long clientId, Long vendorId) {
        Organization client = organizationRepository.findById(clientId)
                .orElseThrow(() -> new ResourceNotFoundException("Client not found with id " + clientId));
        Organization vendor = organizationRepository.findById(vendorId)
                .orElseThrow(() -> new ResourceNotFoundException("Vendor not found with id " + vendorId));

        VendorClient vendorClientRelationship = new VendorClient();
        vendorClientRelationship.setClient(client);
        vendorClientRelationship.setVendor(vendor);
        vendorClientRepository.save(vendorClientRelationship);
        return client;
    }


     // Finds all vendors for a given client, with optional filtering and pagination.


    public Page<OrganizationDto> getVendorsForClient(Long clientId, String companyName, String city, Pageable pageable) {
        //  Get the IDs of all vendors for this client.
        List<Long> vendorIds = vendorClientRepository.findVendorIdsByClientId(clientId);

        //  Create a specification with the filters and the list of vendor IDs.
        Specification<Organization> spec = OrganizationSpecification.findByCriteria(companyName, city, vendorIds);

        //  Call the standard findAll method, which returns Page<Organization>.
        Page<Organization> organizationPage = organizationRepository.findAll(spec, pageable);

        //  Convert the Page<Organization> to Page<OrganizationDto>.
        return organizationPage.map(OrganizationDto::fromEntity);
    }


     // Finds all clients for a given vendor, with optional filtering and pagination.

    public Page<OrganizationDto> getClientsForVendor(Long vendorId, String companyName, String city, Pageable pageable) {
        List<Long> clientIds = vendorClientRepository.findClientIdsByVendorId(vendorId);

        Specification<Organization> spec = OrganizationSpecification.findByCriteria(companyName, city, clientIds);

        Page<Organization> organizationPage = organizationRepository.findAll(spec, pageable);

        return organizationPage.map(OrganizationDto::fromEntity);
    }


    public boolean isVendorOfClient(Long vendorId, Long clientId) {
        return vendorClientRepository.existsByClientIdAndVendorId(clientId, vendorId);
    }
}