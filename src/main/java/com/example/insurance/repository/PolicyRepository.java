package com.example.insurance.repository;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.lang.NonNull;

import com.example.insurance.domain.Policy;

public interface PolicyRepository
    extends JpaRepository<Policy, Long>, JpaSpecificationExecutor<Policy> {

  @Override
  @EntityGraph(attributePaths = {"customer", "coverages"})
  @NonNull
  List<Policy> findAll(@NonNull Specification<Policy> spec);
}
