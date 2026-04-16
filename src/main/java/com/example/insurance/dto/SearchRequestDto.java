package com.example.insurance.dto;

import com.example.insurance.constant.Error;
import com.example.insurance.constant.Operation;
import com.example.insurance.exception.IllegalArgumentException;

import lombok.Getter;

@Getter
public class SearchRequestDto {

  private String column;
  private String value;
  private Operation operation;
  private String joinTable;

  public void validate() {
    if (column == null || column.isBlank()) {
      throw new IllegalArgumentException(Error.EMPTY_COLUMN_FIELD);
    }
    if (value == null || value.isBlank()) {
      throw new IllegalArgumentException(Error.EMPTY_VALUE_FIELD);
    }
    if (operation == null) {
      throw new IllegalArgumentException(Error.EMPTY_OPERATION_FIELD);
    }
  }
}
