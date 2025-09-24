package com.maintaintoronto.restapis;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.maintaintoronto.model.Company;
import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.model.User;
import com.maintaintoronto.repository.CompanyRepository;
import com.maintaintoronto.repository.ServiceRequestRepository;
import com.maintaintoronto.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/user")
public class UserRestController {
	@Autowired
    private UserRepository userRepo;

    @Autowired
    private ServiceRequestRepository serviceRequestRepo;

    @Autowired
    private CompanyRepository companyRepo;

    // Get all service requests for logged-in user
    @GetMapping("/requests")
    public List<ServiceRequest> getUserRequests(HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            throw new RuntimeException("User not logged in");
        }
        return serviceRequestRepo.findByUserUserId(user.getUserId());
    }

    // Update status of a service request by user
    @PutMapping("/requests/{requestId}/status")
    public void updateRequestStatus(@PathVariable Long requestId, @RequestParam String status, HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            throw new RuntimeException("User not logged in");
        }
        ServiceRequest request = serviceRequestRepo.findById(requestId).orElseThrow(() -> new RuntimeException("Request not found"));
        if (!request.getUser().getUserId().equals(user.getUserId())) {
            throw new RuntimeException("Unauthorized");
        }
        request.setStatus(status);
        serviceRequestRepo.save(request);
    }

    // Get companies filtered by max cost and min rating
    @GetMapping("/companies")
    public List<Company> getCompaniesFiltered(@RequestParam double maxCost, @RequestParam int minRating) {
        // Filter companies that do Snow Removal or Lawn Mowing (assuming both), meet cost and rating criteria
        return companyRepo.findAll().stream()
                .filter(c -> (c.getServiceCostPerSqft() <= maxCost) &&
                             (c.getRating() != null && c.getRating() >= minRating) &&
                             (c.isDoesSnowRemoval() || c.isDoesLawnMowing()))
                .collect(Collectors.toList());
    }

    // Create new service request
    @PostMapping("/requests")
    public ServiceRequest createServiceRequest(@RequestBody ServiceRequest newRequest, HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            throw new RuntimeException("User not logged in");
        }
        newRequest.setUser(user);
        newRequest.setRequestDate(java.time.LocalDate.now());
        newRequest.setStatus("Open");
        return serviceRequestRepo.save(newRequest);
    }
}
