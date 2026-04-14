package com.example.insurance.service.strategy.impl;

import com.example.insurance.constant.Operation;
import com.example.insurance.service.strategy.FilterStrategy;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.JoinType;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Component;

@Component
public class JoinStrategy implements FilterStrategy {

    @Override
    public Operation getOperation() {
        return Operation.JOIN;
    }

    @Override
    public <T> Predicate buildPredicate(Root<T> root, CriteriaBuilder cb, ResolvedSearchRequest request) {
        return cb.equal(
                root.join(request.getJoinTable(), JoinType.LEFT).get(request.getColumn()),
                request.getSingleValue()
        );
    }
}
