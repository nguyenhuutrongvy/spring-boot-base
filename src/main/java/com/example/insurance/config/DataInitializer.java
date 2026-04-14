package com.example.insurance.config;

import com.example.insurance.domain.Coverage;
import com.example.insurance.domain.Customer;
import com.example.insurance.domain.Policy;
import com.example.insurance.repository.CoverageRepository;
import com.example.insurance.repository.CustomerRepository;
import com.example.insurance.repository.PolicyRepository;
import jakarta.transaction.Transactional;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final CustomerRepository customerRepository;
    private final CoverageRepository coverageRepository;
    private final PolicyRepository policyRepository;

    public DataInitializer(
            CustomerRepository customerRepository,
            CoverageRepository coverageRepository,
            PolicyRepository policyRepository) {
        this.customerRepository = customerRepository;
        this.coverageRepository = coverageRepository;
        this.policyRepository = policyRepository;
    }

    @Override
    @Transactional
    public void run(String... args) {
        if (customerRepository.count() > 0) {
            return;
        }

        Customer alice = customerRepository.save(new Customer("Alice Carter", "Austin"));
        Customer bob = customerRepository.save(new Customer("Bob Nguyen", "Seattle"));
        Customer claire = customerRepository.save(new Customer("Claire Evans", "Denver"));

        Coverage dental = coverageRepository.save(new Coverage("Dental"));
        Coverage accident = coverageRepository.save(new Coverage("Accident"));
        Coverage vision = coverageRepository.save(new Coverage("Vision"));
        Coverage travel = coverageRepository.save(new Coverage("Travel"));

        Policy p1 = new Policy("POL-1001", "HEALTH", "ACTIVE", new BigDecimal("120.50"), alice);
        p1.addCoverage(dental);
        p1.addCoverage(vision);

        Policy p2 = new Policy("POL-1002", "AUTO", "ACTIVE", new BigDecimal("89.99"), bob);
        p2.addCoverage(accident);

        Policy p3 = new Policy("POL-1003", "TRAVEL", "EXPIRED", new BigDecimal("55.25"), claire);
        p3.addCoverage(travel);

        Policy p4 = new Policy("POL-1004", "HEALTH", "PENDING", new BigDecimal("140.00"), bob);
        p4.addCoverage(dental);
        p4.addCoverage(accident);

        policyRepository.saveAll(List.of(p1, p2, p3, p4));
    }
}
