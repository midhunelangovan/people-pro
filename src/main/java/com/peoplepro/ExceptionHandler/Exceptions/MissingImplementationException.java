package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class MissingImplementationException extends BaseException {
    MissingImplementationException(String errorCode) {
        super(errorCode);
    }
}