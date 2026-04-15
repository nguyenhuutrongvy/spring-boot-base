package com.example.insurance.service.strategy.impl;

import org.springframework.stereotype.Component;

import com.example.insurance.constant.GlobalOperator;
import com.example.insurance.service.strategy.GlobalOperatorStrategy;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;

@Component
public class AndOperatorStrategy implements GlobalOperatorStrategy {

  @Override
  public GlobalOperator getGlobalOperator() {
    return GlobalOperator.AND;
  }

  @Override
  public Predicate combine(CriteriaBuilder cb, Predicate[] predicates) {
    return cb.and(predicates);
  }
}
