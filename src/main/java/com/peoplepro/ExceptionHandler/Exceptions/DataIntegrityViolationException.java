package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class DataIntegrityViolationException extends BaseException {

    public DataIntegrityViolationException(String errorCode, String errorMessage) {
        super(errorCode, errorMessage);
    }

    public DataIntegrityViolationException(String errorCode) {
        super(errorCode);
    }
}
