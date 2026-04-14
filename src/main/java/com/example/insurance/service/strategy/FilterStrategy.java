package com.example.insurance.service.strategy;

import com.example.insurance.constant.Operation;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

public interface FilterStrategy {

    Operation getOperation();

    <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, ResolvedSearchRequest request);
}
