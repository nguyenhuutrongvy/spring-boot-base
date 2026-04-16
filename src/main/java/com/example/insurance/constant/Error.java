package com.example.insurance.constant;

import lombok.Getter;

@Getter
public enum Error {
  BAD_REQUEST("MSG400", "Bad Request"),
  UNAUTHORIZED("MSG401", "Unauthorized"),
  ACCESS_DENIED("MSG403", "Access denied"),
  RESOURCE_NOT_FOUND("MSG404", "Resource not found"),
  RESOURCE_ALREADY_EXISTS("MSG409", "Resource already exists"),
  ARGUMENT_NOT_VALID("MSG422", "Argument not valid"),
  RESOURCE_LOCKED("MSG423", "Resource is currently being processed and cannot modified"),
  INTERNAL_SERVER("MSG500", "Internal server error"),
  SERVICE_TIMEOUT("MSG504", "Service timeout"),

  JOIN_OPERATOR_MISSING_TABLE("MSG900", "joinTable is required when operation is JOIN"),
  BETWEEN_OPERATOR_INVALID_VALUE("MSG901", "BETWEEN expects value format 'min,max'"),
  IN_OPERATOR_INVALID_VALUE("MSG902", "IN expects value format 'a,b,c'"),
  REQUIRED_GLOBAL_OPERATOR("MSG903", "Global operator is required"),
  EMPTY_SEARCH_REQUEST("MSG904", "Search requests cannot be empty"),
  EMPTY_COLUMN_FIELD("MSG905", "Column is required"),
  EMPTY_VALUE_FIELD("MSG906", "Value is required"),
  EMPTY_OPERATION_FIELD("MSG907", "Operation is required");

  private final String code;
  private final String message;

  Error(String code, String message) {
    this.code = code;
    this.message = message;
  }
}
