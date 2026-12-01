package com.example.crudwithvaadin;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class CustomerStatisticsControllerTests {

    @Autowired
    private CustomerRepository repository;

    @Test
    void totalIsCountedFromTheDatabaseAndNotHardcoded() {
        CustomerStatisticsController controller = new CustomerStatisticsController(repository);
        long before = controller.statistics().totalCustomers();

        repository.save(new Customer("Stats", "Test One"));
        repository.save(new Customer("Stats", "Test Two"));
        assertEquals(before + 2, controller.statistics().totalCustomers());

        repository.deleteAll(repository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase("Stats", "Stats"));
        assertEquals(before, controller.statistics().totalCustomers());
    }

    @Test
    void containsTheContributorStudentId() {
        CustomerStatisticsController controller = new CustomerStatisticsController(repository);
        assertEquals("74026", controller.statistics().contributorStudentId());
    }
}
