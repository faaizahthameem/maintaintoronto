package com.maintaintoronto.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maintaintoronto.model.Company;
import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.model.User;
import com.maintaintoronto.repository.CompanyRepository;
import com.maintaintoronto.repository.ServiceRequestRepository;

@Service
public class UserService {
	@Autowired
    private ServiceRequestRepository serviceRequestRepo;

    @Autowired
    private CompanyRepository companyRepo;

    public List<ServiceRequest> getUserRequests(String userId) {
        return serviceRequestRepo.findByUserUserId(userId);
    }

    public ServiceRequest createServiceRequest(ServiceRequest request, User user) {
        request.setUser(user);
        request.setRequestDate(LocalDate.now());
        request.setStatus("Open");
        return serviceRequestRepo.save(request);
    }

    public void updateRequestStatus(Long requestId, String status, String userId) {
        ServiceRequest request = serviceRequestRepo.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Request not found"));

        if (!request.getUser().getUserId().equals(userId)) {
            throw new RuntimeException("Unauthorized operation");
        }

        request.setStatus(status);
        serviceRequestRepo.save(request);
    }

    public List<Company> getFilteredCompanies(String serviceRequested, double maxCost, int minRating) {
        return companyRepo.findFilteredCompanies(serviceRequested, maxCost, minRating);
    }
}
