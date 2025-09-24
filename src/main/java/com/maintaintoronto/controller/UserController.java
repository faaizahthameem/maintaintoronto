package com.maintaintoronto.controller;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.maintaintoronto.model.Company;
import com.maintaintoronto.model.ServiceRequest;
import com.maintaintoronto.model.User;
import com.maintaintoronto.repository.CompanyRepository;
import com.maintaintoronto.repository.ServiceRequestRepository;
import com.maintaintoronto.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/user")
public class UserController {
	@Autowired
    private ServiceRequestRepository serviceRequestRepo;

    @Autowired
    private CompanyRepository companyRepo;

    // Show user home page with list of service requests
    @GetMapping("/home")
    public String userHome(HttpSession session, Model model) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/";
        }

        List<ServiceRequest> requests = serviceRequestRepo.findAll().stream()
                .filter(r -> r.getUser().getUserId().equals(user.getUserId()))
                .toList();

        model.addAttribute("requests", requests);
        model.addAttribute("loggedUser", user);

        return "user-home";
    }

    // Show form for new service request (GET)
    @GetMapping("/request/new")
    public String newRequestForm(Model model, HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/";
        }

        model.addAttribute("loggedUser", user);
        return "new-service-request";
    }

    // POST: filter companies based on criteria
    @PostMapping("/request/new")
    public String filterCompanies(@RequestParam String serviceRequested,
                                  @RequestParam double maxCost,
                                  @RequestParam int minRating,
                                  Model model,
                                  HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/";
        }

        // Optional: Validate serviceRequested
        if (!serviceRequested.equals("Snow Removal") && !serviceRequested.equals("Lawn Mowing")) {
            throw new IllegalArgumentException("Invalid service type: " + serviceRequested);
        }

        List<Company> filteredCompanies = companyRepo.findFilteredCompanies(serviceRequested, maxCost, minRating);

        model.addAttribute("filteredCompanies", filteredCompanies);
        model.addAttribute("serviceRequested", serviceRequested);
        model.addAttribute("maxCost", maxCost);
        model.addAttribute("minRating", minRating);
        model.addAttribute("loggedUser", user);

        return "new-service-request";
    }

    // POST: create new service request with chosen company
    @PostMapping("/request/create")
    public String createRequest(@RequestParam String serviceRequested,
                                @RequestParam String companyId,
                                HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/";
        }

        Company company = companyRepo.findById(companyId).orElse(null);
        if (company == null) {
            return "redirect:/user/request/new?error=InvalidCompany";
        }

        ServiceRequest request = new ServiceRequest();
        request.setUser(user);
        request.setCompany(company);
        request.setServiceRequested(serviceRequested);
        request.setRequestDate(LocalDate.now());
        request.setStatus("Open");

        serviceRequestRepo.save(request);

        return "redirect:/user/home";
    }

    // Update status of a service request (including cancel option)
    @PostMapping("/request/update-status")
    public String updateRequestStatus(@RequestParam Long requestId,
                                      @RequestParam String status,
                                      HttpSession session) {
        User user = (User) session.getAttribute("loggedUser");
        if (user == null) {
            return "redirect:/";
        }

        ServiceRequest request = serviceRequestRepo.findById(requestId).orElse(null);
        if (request != null && request.getUser().getUserId().equals(user.getUserId())) {
            request.setStatus(status);
            serviceRequestRepo.save(request);
        }

        return "redirect:/user/home";
    }
}
