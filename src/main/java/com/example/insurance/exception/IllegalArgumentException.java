package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class IllegalArgumentException extends BaseException {
  public IllegalArgumentException() {
    super(Error.ARGUMENT_NOT_VALID);
  }

  public IllegalArgumentException(Error error) {
    super(error);
  }
}
