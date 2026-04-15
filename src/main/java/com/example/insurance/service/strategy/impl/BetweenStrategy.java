package com.example.insurance.service.strategy.impl;

import java.util.List;

import org.springframework.stereotype.Component;

import com.example.insurance.constant.Operation;
import com.example.insurance.service.strategy.FilterStrategy;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;
import com.example.insurance.service.strategy.support.ComparableValueSupport;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Component
public class BetweenStrategy implements FilterStrategy {

  @Override
  public Operation getOperation() {
    return Operation.BETWEEN;
  }

  @Override
  @SuppressWarnings("unchecked")
  public <T> Predicate buildPredicate(
      Root<T> root, CriteriaBuilder cb, ResolvedSearchRequest request) {
    List<Object> values = request.getValues();
    return cb.between(
        root.get(request.getColumn()),
        ComparableValueSupport.asComparable(values.get(0)),
        ComparableValueSupport.asComparable(values.get(1)));
  }
}
