package com.example.insurance.service.strategy.impl;

import org.springframework.stereotype.Component;

import com.example.insurance.constant.Operation;
import com.example.insurance.service.strategy.FilterStrategy;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;
import com.example.insurance.service.strategy.support.ComparableValueSupport;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Component
public class GreaterThanStrategy implements FilterStrategy {

  @Override
  public Operation getOperation() {
    return Operation.GREATER_THAN;
  }

  @Override
  @SuppressWarnings("unchecked")
  public <T> Predicate buildPredicate(
      Root<T> root, CriteriaBuilder cb, ResolvedSearchRequest request) {
    return cb.greaterThan(
        root.get(request.getColumn()),
        ComparableValueSupport.asComparable(request.getSingleValue()));
  }
}
