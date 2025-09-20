// In VendorClientRepository.java
package com.recruitmentmanagement.repository;

import com.recruitmentmanagement.entities.VendorClient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface VendorClientRepository extends JpaRepository<VendorClient, Long> {

    boolean existsByClientIdAndVendorId(Long clientId, Long vendorId);

    //  method to get vendor IDs for a client
    @Query("SELECT vc.vendor.id FROM VendorClient vc WHERE vc.client.id = :clientId")
    List<Long> findVendorIdsByClientId(@Param("clientId") Long clientId);

    //  method to get client IDs for a vendor
    @Query("SELECT vc.client.id FROM VendorClient vc WHERE vc.vendor.id = :vendorId")
    List<Long> findClientIdsByVendorId(@Param("vendorId") Long vendorId);
}