package com.recruitmentmanagement.repository;

import com.recruitmentmanagement.entities.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    List<Candidate> findByOrganization_Id(Long organizationId);
    @Query("SELECT DISTINCT c FROM Candidate c " +
            "LEFT JOIN c.applications app " +
            "WHERE c.organization.id = :orgId OR app.job.organization.id = :orgId")
    List<Candidate>findVisibleCandidates(@Param("orgId") Long organizationId);
}
