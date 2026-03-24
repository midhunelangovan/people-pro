package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class AccessDeniedException extends BaseException {
    public AccessDeniedException(String errorCode) {
        super(errorCode);
    }
}
