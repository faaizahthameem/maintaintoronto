package com.maintaintoronto.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.maintaintoronto.model.Company;
import com.maintaintoronto.model.User;
import com.maintaintoronto.repository.CompanyRepository;
import com.maintaintoronto.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {
	 @Autowired
	    private UserRepository userRepo;

	    @Autowired
	    private CompanyRepository companyRepo;

	    @Autowired
	    private PasswordEncoder passwordEncoder;

	    // Show login / index page
	    @GetMapping("/")
	    public String showLoginPage() {
	        return "index"; // Thymeleaf template with login and register forms
	    }

	    // Process login
	    @PostMapping("/login")
	    public String login(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
	        // Try user login
	        User user = userRepo.findById(email).orElse(null);
	        if (user != null && passwordEncoder.matches(password, user.getPassword())) {
	            session.setAttribute("loggedUser", user);
	            session.setAttribute("role", user.isAdmin() ? "admin" : "user");
	            if (user.isAdmin()) {
	                return "redirect:/admin/dashboard";
	            } else {
	                return "redirect:/user/home";
	            }
	        }

	        // Try company login
	        Company company = companyRepo.findById(email).orElse(null);
	        if (company != null && passwordEncoder.matches(password, company.getPassword())) {
	            session.setAttribute("loggedCompany", company);
	            session.setAttribute("role", "company");
	            return "redirect:/company/home";
	        }

	        model.addAttribute("error", "Invalid email or password");
	        return "index";
	    }

	    // User registration page
	    @GetMapping("/register/user")
	    public String showUserRegistrationForm(Model model) {
	        model.addAttribute("user", new User());
	        return "register-user";
	    }

	    // Process user registration
	    @PostMapping("/register/user")
	    public String registerUser(@ModelAttribute User user, Model model) {
	        if (userRepo.existsById(user.getUserId())) {
	            model.addAttribute("error", "User email already exists");
	            return "register-user";
	        }
	        user.setAdmin(false);
	        user.setPassword(passwordEncoder.encode(user.getPassword()));
	        userRepo.save(user);
	        return "redirect:/";
	    }

	    // Company registration page
	    @GetMapping("/register/company")
	    public String showCompanyRegistrationForm(Model model) {
	        model.addAttribute("company", new Company());
	        return "register-company";
	    }

	    // Process company registration
	    @PostMapping("/register/company")
	    public String registerCompany(@ModelAttribute Company company, Model model) {
	        if (companyRepo.existsById(company.getCompanyId())) {
	            model.addAttribute("error", "Company email already exists");
	            return "register-company";
	        }
	        company.setPassword(passwordEncoder.encode(company.getPassword()));
	        companyRepo.save(company);
	        return "redirect:/";
	    }

	    // Logout
	    @GetMapping("/logout")
	    public String logout(HttpSession session) {
	        session.invalidate();
	        return "redirect:/";
	    }
}
