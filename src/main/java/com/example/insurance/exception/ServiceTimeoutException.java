package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class ServiceTimeoutException extends BaseException {
  public ServiceTimeoutException() {
    super(Error.SERVICE_TIMEOUT);
  }

  public ServiceTimeoutException(Error error) {
    super(error);
  }
}
