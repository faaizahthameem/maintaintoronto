package com.maintaintoronto.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "companies")
public class Company {
	@Id
    @Email
    @Column(name = "company_id", nullable = false, unique = true)
    private String companyId;  // email as ID

    @NotBlank
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    private String password;

    @NotBlank
    @Column(name = "company_name")
    private String companyName;

    @NotBlank
    private String address;

    @Min(1)
    @Max(5)
    private Integer rating;

    @Column(name = "does_snow_removal", nullable = false)
    private boolean doesSnowRemoval;

    @Column(name = "does_lawn_mowing", nullable = false)
    private boolean doesLawnMowing;

    @Column(name = "service_cost_per_sqft", nullable = false)
    private Double serviceCostPerSqft;

    @OneToMany(mappedBy = "company", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ServiceRequest> serviceRequests;

    public Company() {
    }

    // Getters and setters

    public String getCompanyId() {
        return companyId;
    }

    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Integer getRating() {
        return rating;
    }

    public void setRating(Integer rating) {
        this.rating = rating;
    }

    public boolean isDoesSnowRemoval() {
        return doesSnowRemoval;
    }

    public void setDoesSnowRemoval(boolean doesSnowRemoval) {
        this.doesSnowRemoval = doesSnowRemoval;
    }

    public boolean isDoesLawnMowing() {
        return doesLawnMowing;
    }

    public void setDoesLawnMowing(boolean doesLawnMowing) {
        this.doesLawnMowing = doesLawnMowing;
    }

    public Double getServiceCostPerSqft() {
        return serviceCostPerSqft;
    }

    public void setServiceCostPerSqft(Double serviceCostPerSqft) {
        this.serviceCostPerSqft = serviceCostPerSqft;
    }

    public List<ServiceRequest> getServiceRequests() {
        return serviceRequests;
    }

    public void setServiceRequests(List<ServiceRequest> serviceRequests) {
        this.serviceRequests = serviceRequests;
    }
}
