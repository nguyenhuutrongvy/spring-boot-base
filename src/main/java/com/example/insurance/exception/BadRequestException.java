package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class BadRequestException extends BaseException {
  public BadRequestException() {
    super(Error.BAD_REQUEST);
  }

  public BadRequestException(Error error) {
    super(error);
  }
}
