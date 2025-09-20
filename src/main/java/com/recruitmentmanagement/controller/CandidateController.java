package com.recruitmentmanagement.controller;

import com.recruitmentmanagement.dto.CandidateResponseDto;
import com.recruitmentmanagement.security.CustomUserDetails;
import com.recruitmentmanagement.service.CandidateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
@Tag(name = "Candidate", description = "APIs for managing candidate visibility and access")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @GetMapping("/visible")
    @PreAuthorize("hasRole('ORGADMIN')")
    @Operation(
            summary = "Get visible candidates for the organization",
            description = "Returns a list of candidates who are currently visible to the authenticated ORGADMIN's organization."
    )
    public ResponseEntity<List<CandidateResponseDto>> getVisibleCandidates(
            @AuthenticationPrincipal CustomUserDetails currentUser) {
        // Fetch candidates visible to the organization of the authenticated user
        List<CandidateResponseDto> candidates = candidateService.getVisibleCandidates(currentUser.getUserEntity().getOrganization());
        // Return 200 OK with the list of candidates as JSON
        return ResponseEntity.ok(candidates);
    }
}
