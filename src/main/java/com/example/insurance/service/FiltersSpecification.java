package com.example.insurance.service;

import com.example.insurance.constant.GlobalOperator;
import com.example.insurance.dto.SearchRequestDto;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface FiltersSpecification<T> {

    Specification<T> getSearchSpecification(List<SearchRequestDto> searchRequestDtos, GlobalOperator globalOperator);
}
