package com.example.insurance.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Policy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String policyNumber;

    @Column(nullable = false)
    private String productType;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal premium;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @ManyToMany
    @JoinTable(
            name = "policy_coverage",
            joinColumns = @JoinColumn(name = "policy_id"),
            inverseJoinColumns = @JoinColumn(name = "coverage_id")
    )
    private Set<Coverage> coverages = new HashSet<>();

    protected Policy() {
    }

    public Policy(String policyNumber, String productType, String status, BigDecimal premium, Customer customer) {
        this.policyNumber = policyNumber;
        this.productType = productType;
        this.status = status;
        this.premium = premium;
        this.customer = customer;
    }

    public void addCoverage(Coverage coverage) {
        this.coverages.add(coverage);
        coverage.getPolicies().add(this);
    }

    public Long getId() {
        return id;
    }

    public String getPolicyNumber() {
        return policyNumber;
    }

    public String getProductType() {
        return productType;
    }

    public String getStatus() {
        return status;
    }

    public BigDecimal getPremium() {
        return premium;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Set<Coverage> getCoverages() {
        return coverages;
    }
}
