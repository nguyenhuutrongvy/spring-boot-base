package com.example.insurance.dto;

import java.util.List;

import com.example.insurance.constant.GlobalOperator;

import lombok.Getter;

@Getter
public class RequestDto {

  private List<SearchRequestDto> searchRequestDto;
  private GlobalOperator globalOperator;

  public void validate() {
    if (globalOperator == null) {
      throw new IllegalArgumentException("Global operator is required");
    }
    if (searchRequestDto == null || searchRequestDto.isEmpty()) {
      throw new IllegalArgumentException("Search requests cannot be empty");
    }
    searchRequestDto.forEach(SearchRequestDto::validate);
  }
}
