package com.maintaintoronto.restapis;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.maintaintoronto.model.Company;
import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.ServiceRequestRepository;

import jakarta.servlet.http.HttpSession;

@RestController
@RequestMapping("/api/company")
public class CompanyRestController {
	@Autowired
    private ServiceRequestRepository serviceRequestRepo;

    @GetMapping("/requests")
    public List<ServiceRequest> getCompanyRequests(HttpSession session) {
        Company company = (Company) session.getAttribute("loggedCompany");
        if (company == null) {
            throw new RuntimeException("Company not logged in");
        }
        return serviceRequestRepo.findByCompanyCompanyId(company.getCompanyId());
    }
}
