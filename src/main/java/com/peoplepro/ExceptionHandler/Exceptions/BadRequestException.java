package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class BadRequestException  extends BaseException {
    BadRequestException(String errorCode){
        super(errorCode);
    }
}
