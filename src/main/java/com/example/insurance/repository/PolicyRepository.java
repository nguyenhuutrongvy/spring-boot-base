package com.example.insurance.repository;

import com.example.insurance.domain.Policy;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.lang.NonNull;

import java.util.List;

public interface PolicyRepository extends JpaRepository<Policy, Long>, JpaSpecificationExecutor<Policy> {

    @Override
    @EntityGraph(attributePaths = {"customer", "coverages"})
    @NonNull
    List<Policy> findAll(@NonNull Specification<Policy> spec);
}
