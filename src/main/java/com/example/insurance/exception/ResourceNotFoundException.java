package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class ResourceNotFoundException extends BaseException {
  public ResourceNotFoundException() {
    super(Error.RESOURCE_NOT_FOUND);
  }

  public ResourceNotFoundException(Error error) {
    super(error);
  }
}
