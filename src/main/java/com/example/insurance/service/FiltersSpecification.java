package com.example.insurance.service;

import org.springframework.data.jpa.domain.Specification;

import com.example.insurance.dto.RequestDto;

public interface FiltersSpecification<T> {

  Specification<T> getSearchSpecification(RequestDto requestDto);
}
