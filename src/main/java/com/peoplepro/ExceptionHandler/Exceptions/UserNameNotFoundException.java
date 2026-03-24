package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class UserNameNotFoundException extends BaseException {
    UserNameNotFoundException(String errorCode) {
        super(errorCode);
    }
}
