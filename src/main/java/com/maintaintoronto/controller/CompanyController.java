package com.maintaintoronto.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.maintaintoronto.model.Company;
import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.repository.ServiceRequestRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class CompanyController {
	@Autowired
    private ServiceRequestRepository serviceRequestRepo;

	@GetMapping("/company/home")
	public String companyHome(HttpSession session, Model model) {
	    Company company = (Company) session.getAttribute("loggedCompany");
	    if (company == null) {
	        return "redirect:/";  // Not logged in as company
	    }

	    List<ServiceRequest> requests = serviceRequestRepo.findAll().stream()
	            .filter(sr -> sr.getCompany().getCompanyId().equals(company.getCompanyId()))
	            .collect(Collectors.toList());

	    model.addAttribute("loggedCompany", company);
	    model.addAttribute("requests", requests);
	    return "company-home";
    }
}
