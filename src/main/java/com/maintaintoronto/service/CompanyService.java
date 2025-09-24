package com.maintaintoronto.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.ServiceRequestRepository;

@Service
public class CompanyService {
	@Autowired
    private ServiceRequestRepository serviceRequestRepo;

    public List<ServiceRequest> getCompanyRequests(String companyId) {
        return serviceRequestRepo.findByCompanyCompanyId(companyId);
    }
}
