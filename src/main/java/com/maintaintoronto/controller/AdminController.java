package com.maintaintoronto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.maintaintoronto.service.AdminService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	@Autowired
    private AdminService adminService;

    @GetMapping("/admin/dashboard")
    public String showAdminDashboard(Model model, HttpSession session) {
        if (!"admin".equals(session.getAttribute("role"))) {
            return "redirect:/";
        }

        // 1. Company Ratings & Closed Request Counts
        var companyRatings = adminService.getCompanyRatingsWithClosedRequestCounts();
        model.addAttribute("companyRatings", companyRatings);

        // 2. Open Requests older than 30 days with user details
        var oldOpenRequests = adminService.getOpenRequestsOlderThan30Days();
        model.addAttribute("oldOpenRequests", oldOpenRequests);

        // 3. ServiceCost & Open Snow Removal Requests counts
        var serviceCostSnowRemoval = adminService.getServiceCostAndOpenSnowRemovalCounts();
        model.addAttribute("serviceCostSnowRemoval", serviceCostSnowRemoval);

        return "admin-dashboard";
    }
    
 // Logout handler
    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/";
    }
}
