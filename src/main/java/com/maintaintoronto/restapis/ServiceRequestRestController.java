package com.maintaintoronto.restapis;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.ServiceRequestRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/servicerequest")
public class ServiceRequestRestController {
	 @Autowired
	    private ServiceRequestRepository serviceRequestRepo;

	    @GetMapping("/all")
	    public List<ServiceRequest> getAllServiceRequests(HttpSession session) {
	        requireAdmin(session);
	        return serviceRequestRepo.findAll();
	    }

	    @DeleteMapping("/{id}")
	    public void deleteRequest(@PathVariable Long id, HttpSession session) {
	        requireAdmin(session);
	        serviceRequestRepo.deleteById(id);
	    }

	    private void requireAdmin(HttpSession session) {
	        if (!"admin".equals(session.getAttribute("role"))) {
	            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
	        }
	    }
}
