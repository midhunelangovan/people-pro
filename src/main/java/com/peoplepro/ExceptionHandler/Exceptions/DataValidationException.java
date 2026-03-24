package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class DataValidationException  extends BaseException {
    public DataValidationException(String errorCode) {
        super(errorCode);
    }
}
