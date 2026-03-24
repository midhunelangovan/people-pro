package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class ValidationFailedException  extends BaseException {
    public ValidationFailedException(String errorCode) {
        super(errorCode);
    }
}