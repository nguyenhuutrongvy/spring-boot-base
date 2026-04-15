package com.example.insurance.service;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;

import com.example.insurance.constant.GlobalOperator;
import com.example.insurance.dto.SearchRequestDto;

public interface FiltersSpecification<T> {

  Specification<T> getSearchSpecification(
      List<SearchRequestDto> searchRequestDtos, GlobalOperator globalOperator);
}
