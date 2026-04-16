package com.example.insurance.service;

import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.example.insurance.constant.Error;
import com.example.insurance.constant.Operation;
import com.example.insurance.dto.RequestDto;
import com.example.insurance.dto.SearchRequestDto;
import com.example.insurance.exception.IllegalArgumentException;

@Component
public class FilterRequestValidator {

  public void validate(RequestDto requestDto) {
    for (SearchRequestDto filter : requestDto.getSearchRequestDto()) {
      validateFilter(filter);
    }
  }

  private void validateFilter(SearchRequestDto filter) {
    if (Operation.JOIN.equals(filter.getOperation())
        && !StringUtils.hasText(filter.getJoinTable())) {
      throw new IllegalArgumentException(Error.JOIN_OPERATOR_MISSING_TABLE);
    }

    if (filter.getOperation() == Operation.BETWEEN && filter.getValue().split(",").length != 2) {
      throw new IllegalArgumentException(Error.BETWEEN_OPERATOR_INVALID_VALUE);
    }

    if (filter.getOperation() == Operation.IN && filter.getValue().split(",").length < 1) {
      throw new IllegalArgumentException(Error.IN_OPERATOR_INVALID_VALUE);
    }
  }
}
