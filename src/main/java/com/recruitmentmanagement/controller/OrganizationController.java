package com.recruitmentmanagement.controller;

import com.recruitmentmanagement.dto.OrganizationDto;
import com.recruitmentmanagement.dto.PaginatedResponseDto;
import com.recruitmentmanagement.service.OrganizationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/organizations")
@Tag(name = "Organization", description = "API for managing Organizations, Vendors, and Clients")
public class OrganizationController {

    @Autowired
    private OrganizationService organizationService;

    @PostMapping("/{clientId}/assign-vendor/{vendorId}")
    @Operation(summary = "Assign a vendor to a client")
    public ResponseEntity<String> assignVendor(@PathVariable Long clientId, @PathVariable Long vendorId) {
        organizationService.assignVendorToClient(clientId, vendorId);
        return ResponseEntity.ok("Vendor assigned successfully.");
    }

    @GetMapping("/{clientId}/vendors")
    @Operation(summary = "Get a paginated and filtered list of vendors for a client")
    public ResponseEntity<PaginatedResponseDto<OrganizationDto>> getAllVendors(
            @PathVariable Long clientId,
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String city,
            Pageable pageable) {

        Page<OrganizationDto> vendorsPage = organizationService.getVendorsForClient(clientId, companyName, city, pageable);
        PaginatedResponseDto<OrganizationDto> response = new PaginatedResponseDto<>(vendorsPage);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{vendorId}/clients")
    @Operation(summary = "Get a paginated and filtered list of clients for a vendor")
    public ResponseEntity<PaginatedResponseDto<OrganizationDto>> getAllClients(
            @PathVariable Long vendorId,
            @RequestParam(required = false) String companyName,
            @RequestParam(required = false) String city,
            Pageable pageable) {

        Page<OrganizationDto> clientsPage = organizationService.getClientsForVendor(vendorId, companyName, city, pageable);
        PaginatedResponseDto<OrganizationDto> response = new PaginatedResponseDto<>(clientsPage);
        return ResponseEntity.ok(response);
    }
}
