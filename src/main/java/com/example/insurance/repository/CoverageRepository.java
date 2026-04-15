package com.example.insurance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.insurance.domain.Coverage;

public interface CoverageRepository extends JpaRepository<Coverage, Long> {}
