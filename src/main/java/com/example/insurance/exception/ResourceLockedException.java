package com.example.insurance.exception;

import com.example.insurance.constant.Error;

public class ResourceLockedException extends BaseException {
  public ResourceLockedException() {
    super(Error.RESOURCE_LOCKED);
  }

  public ResourceLockedException(Error error) {
    super(error);
  }
}
