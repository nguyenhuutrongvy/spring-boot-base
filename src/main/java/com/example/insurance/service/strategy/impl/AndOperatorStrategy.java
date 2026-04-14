package com.example.insurance.service.strategy.impl;

import com.example.insurance.constant.GlobalOperator;
import com.example.insurance.service.strategy.GlobalOperatorStrategy;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import org.springframework.stereotype.Component;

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
