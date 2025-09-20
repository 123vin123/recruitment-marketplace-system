// In repository/specification/OrganizationSpecification.java
package com.recruitmentmanagement.repository.specification;

import com.recruitmentmanagement.entities.Organization;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class OrganizationSpecification {

    public static Specification<Organization> findByCriteria(String companyName, String city, List<Long> orgIds) {
        return (root, query, criteriaBuilder) -> {
            List<Predicate> predicates = new ArrayList<>();

            // Add the new predicate to filter by the list of IDs
            if (orgIds != null && !orgIds.isEmpty()) {
                predicates.add(root.get("id").in(orgIds));
            }

            if (companyName != null && !companyName.isEmpty()) {
                predicates.add(criteriaBuilder.like(criteriaBuilder.lower(root.get("companyName")), "%" + companyName.toLowerCase() + "%"));
            }

            if (city != null && !city.isEmpty()) {
                predicates.add(criteriaBuilder.equal(criteriaBuilder.lower(root.get("city")), city.toLowerCase()));
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}