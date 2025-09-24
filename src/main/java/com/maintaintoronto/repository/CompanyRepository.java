package com.maintaintoronto.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.maintaintoronto.model.Company;

public interface CompanyRepository extends JpaRepository<Company, String> {
	// 1. Company Ratings aggregated by count of Completed Service Requests
    @Query("SELECT c.companyName, c.rating, " +
           "COUNT(CASE WHEN sr.status = 'Complete' THEN 1 ELSE NULL END) AS completedCount " +
           "FROM Company c LEFT JOIN c.serviceRequests sr " +
           "GROUP BY c.companyName, c.rating " +
           "ORDER BY completedCount DESC")
    List<Object[]> findCompanyRatingsWithCompletedRequestCounts();

    // 2. Company ServiceCostPerSqft aggregated by count of Open Snow Removal requests
    @Query("SELECT c.serviceCostPerSqft, COUNT(sr.status) " +
           "FROM Company c JOIN c.serviceRequests sr " +
           "WHERE c.companyId = sr.company.companyId AND sr.status = 'Open' AND sr.serviceRequested = 'Snow Removal' " +
           "GROUP BY c.serviceCostPerSqft ")// +
           //"ORDER BY COUNT(sr) DESC")
    List<Object[]> findServiceCostAndOpenSnowRemovalCounts();

    // 3. Companies filtered by service type, max cost, and min rating (including null ratings)
    @Query("SELECT c FROM Company c " +
           "WHERE ((:serviceRequested = 'Snow Removal' AND c.doesSnowRemoval = true) " +
           "OR (:serviceRequested = 'Lawn Mowing' AND c.doesLawnMowing = true)) " +
           "AND c.serviceCostPerSqft <= :maxCost " +
           "AND (c.rating IS NULL OR c.rating >= :minRating)")
    List<Company> findFilteredCompanies(@Param("serviceRequested") String serviceRequested,
                                        @Param("maxCost") double maxCost,
                                        @Param("minRating") int minRating);
}
