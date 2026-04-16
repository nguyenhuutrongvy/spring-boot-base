package com.example.insurance.dto;

import java.util.List;

import com.example.insurance.constant.Error;
import com.example.insurance.constant.GlobalOperator;
import com.example.insurance.exception.IllegalArgumentException;

import lombok.Getter;

@Getter
public class RequestDto {

  private List<SearchRequestDto> searchRequestDto;
  private GlobalOperator globalOperator;

  public void validate() {
    if (globalOperator == null) {
      throw new IllegalArgumentException(Error.REQUIRED_GLOBAL_OPERATOR);
    }
    if (searchRequestDto == null || searchRequestDto.isEmpty()) {
      throw new IllegalArgumentException(Error.EMPTY_SEARCH_REQUEST);
    }
    searchRequestDto.forEach(SearchRequestDto::validate);
  }
}
