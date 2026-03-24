package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class HeaderNotFoundException extends BaseException {
    HeaderNotFoundException(String errorCode) {
        super(errorCode);
    }
}
