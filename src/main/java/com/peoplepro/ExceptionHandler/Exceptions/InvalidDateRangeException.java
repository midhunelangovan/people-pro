package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class InvalidDateRangeException extends BaseException {
    InvalidDateRangeException(String errorCode) {
        super(errorCode);
    }
}
