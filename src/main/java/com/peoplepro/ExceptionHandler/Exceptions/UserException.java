package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class UserException extends BaseException {
    UserException(String errorCode) {
        super(errorCode);
    }
}