package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class UnauthorizedException extends BaseException {
  public UnauthorizedException() {
    super(Error.UNAUTHORIZED);
  }

  public UnauthorizedException(Error error) {
    super(error);
  }
}
