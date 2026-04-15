package com.example.insurance.dto;

import com.example.insurance.constant.Operation;

import lombok.Getter;

@Getter
public class SearchRequestDto {

  private String column;
  private String value;
  private Operation operation;
  private String joinTable;

  public void validate() {
    if (column == null || column.isBlank()) {
      throw new IllegalArgumentException("Column is required");
    }
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException("Value is required");
    }
    if (operation == null) {
      throw new IllegalArgumentException("Operation is required");
    }
  }
}
