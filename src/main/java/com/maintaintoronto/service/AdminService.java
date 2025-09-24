package com.maintaintoronto.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.CompanyRepository;
import com.maintaintoronto.repository.ServiceRequestRepository;

@Service
public class AdminService {
	 @Autowired
	    private CompanyRepository companyRepo;

	    @Autowired
	    private ServiceRequestRepository serviceRequestRepo;

	    // 1.
	    public List<Object[]> getCompanyRatingsWithClosedRequestCounts() {
	        return companyRepo.findCompanyRatingsWithCompletedRequestCounts();
	    }


	    // 2.
	    public List<ServiceRequest> getOpenRequestsOlderThan30Days() {
	        LocalDate cutoffDate = LocalDate.now().minusDays(30);
	        return serviceRequestRepo.findOpenRequestsOlderThan(cutoffDate);
	    }

	    // 3.
	    public List<Object[]> getServiceCostAndOpenSnowRemovalCounts() {
	        return companyRepo.findServiceCostAndOpenSnowRemovalCounts();
	    }
}