package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class AccessDeniedException extends BaseException {
  public AccessDeniedException() {
    super(Error.ACCESS_DENIED);
  }

  public AccessDeniedException(Error error) {
    super(error);
  }
}
