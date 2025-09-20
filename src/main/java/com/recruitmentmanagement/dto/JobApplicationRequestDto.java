package com.recruitmentmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobApplicationRequestDto {
    // dto for the assigning a candidate to a job.
    private Long jobId;
    private Long candidateId;
    // client organization id will be retrieved from the authenticated user's context
}
