package com.example.crudwithvaadin;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * GET /api/customers/statistics
 *
 * Returns the number of customers currently stored in the database together with the
 * student ID of the person who implemented this endpoint. The total is counted on every
 * request, so it always reflects the real data (customers added or deleted through the
 * REST API or through the web interface).
 */
@RestController
public class CustomerStatisticsController {

    /** Student ID of the contributor who implemented this endpoint. */
    static final String CONTRIBUTOR_STUDENT_ID = "74026";

    private final CustomerRepository repository;

    public CustomerStatisticsController(CustomerRepository repository) {
        this.repository = repository;
    }

    // A literal path wins over the "/api/customers/{id}" mapping in CustomerRestController.
    @GetMapping("/api/customers/statistics")
    public CustomerStatistics statistics() {
        return new CustomerStatistics(repository.count(), CONTRIBUTOR_STUDENT_ID);
    }

    public record CustomerStatistics(long totalCustomers, String contributorStudentId) {}
}
