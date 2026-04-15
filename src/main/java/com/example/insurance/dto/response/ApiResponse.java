package com.example.insurance.dto.response;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonInclude;

import lombok.Builder;
import lombok.Getter;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@Getter
public class ApiResponse<T> {
  private final boolean status;

  private final String code;

  private final String message;

  private final LocalDateTime timestamp = LocalDateTime.now();

  private final T data;

  public static <T> ApiResponse<T> success() {
    return ApiResponse.<T>builder().status(true).message("success").build();
  }

  public static <T> ApiResponse<T> success(T data) {
    return ApiResponse.<T>builder().status(true).message("success").data(data).build();
  }

  public static <T> ApiResponse<T> error(String message) {
    return ApiResponse.<T>builder().status(false).message(message).build();
  }
}
