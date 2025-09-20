package com.recruitmentmanagement.controller;

import com.recruitmentmanagement.dto.UserCreateRequestDto;
import com.recruitmentmanagement.entities.User;
import com.recruitmentmanagement.security.CustomUserDetails;
import com.recruitmentmanagement.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User", description = "API for User Management")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping
    @PreAuthorize("hasRole('ORGADMIN')")
    @Operation(summary = "Create a new user (ORGADMIN only)")
    public ResponseEntity<String> createUser(
            @RequestBody UserCreateRequestDto request,
            @AuthenticationPrincipal CustomUserDetails currentUser) {

        User creator = currentUser.getUserEntity();
        userService.createUser(request, creator);
        return ResponseEntity.ok("User created successfully");
    }
}
