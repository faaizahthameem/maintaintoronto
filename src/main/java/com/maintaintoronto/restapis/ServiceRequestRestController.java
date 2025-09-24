package com.maintaintoronto.restapis;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.ServiceRequestRepository;

@RestController
@RequestMapping("/api/servicerequest")
public class ServiceRequestRestController {
	 @Autowired
	    private ServiceRequestRepository serviceRequestRepo;

	    @GetMapping("/all")
	    public List<ServiceRequest> getAllServiceRequests() {
	        return serviceRequestRepo.findAll();
	    }

	    @DeleteMapping("/{id}")
	    public void deleteRequest(@PathVariable Long id) {
	        serviceRequestRepo.deleteById(id);
	    }
}
