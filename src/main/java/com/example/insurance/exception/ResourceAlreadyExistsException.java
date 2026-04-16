package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class ResourceAlreadyExistsException extends BaseException {
  public ResourceAlreadyExistsException() {
    super(Error.RESOURCE_ALREADY_EXISTS);
  }

  public ResourceAlreadyExistsException(Error error) {
    super(error);
  }
}
