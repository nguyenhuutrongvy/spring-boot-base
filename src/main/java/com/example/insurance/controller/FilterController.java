package com.example.insurance.controller;

import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.insurance.domain.Policy;
import com.example.insurance.dto.RequestDto;
import com.example.insurance.dto.response.ApiResponse;
import com.example.insurance.repository.PolicyRepository;
import com.example.insurance.service.FilterRequestValidator;
import com.example.insurance.service.FiltersSpecification;

@RestController
@RequestMapping("/api/v1/filter")
public class FilterController {

  private final PolicyRepository policyRepository;
  private final FiltersSpecification<Policy> filtersSpecification;
  private final FilterRequestValidator filterRequestValidator;

  public FilterController(
      PolicyRepository policyRepository,
      FiltersSpecification<Policy> filtersSpecification,
      FilterRequestValidator filterRequestValidator) {
    this.policyRepository = policyRepository;
    this.filtersSpecification = filtersSpecification;
    this.filterRequestValidator = filterRequestValidator;
  }

  @PostMapping("/specification")
  public ResponseEntity<ApiResponse<List<Policy>>> getFiltered(@RequestBody RequestDto requestDto) {
    filterRequestValidator.validate(requestDto);
    Specification<Policy> specification = filtersSpecification.getSearchSpecification(requestDto);
    return ResponseEntity.ok(ApiResponse.success(policyRepository.findAll(specification)));
  }
}
