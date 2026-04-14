package com.example.insurance.service.strategy.impl;

import com.example.insurance.constant.Operation;
import com.example.insurance.service.strategy.FilterStrategy;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Component;

@Component
public class LikeStrategy implements FilterStrategy {

    @Override
    public Operation getOperation() {
        return Operation.LIKE;
    }

    @Override
    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, ResolvedSearchRequest request) {
        return cb.like(cb.lower(root.get(request.getColumn()).as(String.class)),
                "%" + request.getSingleValue().toString().toLowerCase() + "%");
    }
}
