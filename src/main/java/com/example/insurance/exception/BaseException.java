package com.example.insurance.exception;

import com.example.insurance.constant.Error;

import lombok.Getter;

@Getter
public abstract class BaseException extends RuntimeException {
  private final Error error;

  public BaseException(Error error) {
    super(error.getMessage());
    this.error = error;
  }
}
