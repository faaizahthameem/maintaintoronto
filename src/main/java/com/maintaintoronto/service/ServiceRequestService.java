package com.maintaintoronto.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.ServiceRequestRepository;

@Service
public class ServiceRequestService {
	@Autowired
    private ServiceRequestRepository serviceRequestRepo;

    public List<ServiceRequest> getAllServiceRequests() {
        return serviceRequestRepo.findAll();
    }

    public void deleteRequest(Long id) {
        serviceRequestRepo.deleteById(id);
    }
}
