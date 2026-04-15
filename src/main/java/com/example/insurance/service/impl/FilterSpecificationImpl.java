package com.example.insurance.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Service;

import com.example.insurance.constant.GlobalOperator;
import com.example.insurance.constant.Operation;
import com.example.insurance.dto.RequestDto;
import com.example.insurance.dto.SearchRequestDto;
import com.example.insurance.service.FiltersSpecification;
import com.example.insurance.service.RequestValueResolver;
import com.example.insurance.service.strategy.FilterStrategy;
import com.example.insurance.service.strategy.GlobalOperatorStrategy;
import com.example.insurance.service.strategy.model.ResolvedSearchRequest;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;

@Service
public class FilterSpecificationImpl<T> implements FiltersSpecification<T> {

  private final Map<Operation, FilterStrategy> strategyMap;
  private final Map<GlobalOperator, GlobalOperatorStrategy> logicalStrategyMap;
  private final RequestValueResolver requestValueResolver;

  public FilterSpecificationImpl(
      List<FilterStrategy> strategies,
      List<GlobalOperatorStrategy> logicalStrategies,
      RequestValueResolver requestValueResolver) {
    this.strategyMap =
        strategies.stream()
            .collect(Collectors.toMap(FilterStrategy::getOperation, strategy -> strategy));
    this.logicalStrategyMap =
        logicalStrategies.stream()
            .collect(
                Collectors.toMap(GlobalOperatorStrategy::getGlobalOperator, strategy -> strategy));
    this.requestValueResolver = requestValueResolver;
  }

  @Override
  public Specification<T> getSearchSpecification(RequestDto requestDto) {
    requestDto.validate();
    return createSpecification(requestDto);
  }

  @NonNull
  private Specification<T> createSpecification(RequestDto requestDto) {
    List<SearchRequestDto> searchRequestDtos = requestDto.getSearchRequestDto();
    GlobalOperator globalOperator = requestDto.getGlobalOperator();

    return (@NonNull Root<T> root,
        @NonNull CriteriaQuery<?> query,
        @NonNull CriteriaBuilder cb) -> {
      query.distinct(true);

      List<Predicate> predicates = new ArrayList<>();
      for (SearchRequestDto dto : searchRequestDtos) {
        FilterStrategy strategy = strategyMap.get(dto.getOperation());
        if (strategy == null) {
          throw new IllegalStateException("Unexpected operation: " + dto.getOperation());
        }

        ResolvedSearchRequest resolved = requestValueResolver.resolve(root, dto);
        predicates.add(strategy.buildPredicate(root, cb, resolved));
      }

      GlobalOperatorStrategy globalStrategy = logicalStrategyMap.get(globalOperator);
      if (globalStrategy == null) {
        throw new IllegalStateException("Unexpected global operator: " + globalOperator);
      }

      return globalStrategy.combine(cb, predicates.toArray(new Predicate[0]));
    };
  }
}
