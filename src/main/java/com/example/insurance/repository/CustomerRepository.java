package com.example.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance.domain.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {}
