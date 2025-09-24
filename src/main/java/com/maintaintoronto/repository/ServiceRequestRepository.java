package com.maintaintoronto.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.maintaintoronto.model.ServiceRequest;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {
	 // Service Requests Open for more than 30 days with impacted user details
	@Query("SELECT sr FROM ServiceRequest sr WHERE sr.status = 'Open' AND sr.requestDate <= :cutoffDate")
	List<ServiceRequest> findOpenRequestsOlderThan(@Param("cutoffDate") LocalDate cutoffDate);
    
    List<ServiceRequest> findByUserUserId(String userId);

    List<ServiceRequest> findByCompanyCompanyId(String companyId);
}
