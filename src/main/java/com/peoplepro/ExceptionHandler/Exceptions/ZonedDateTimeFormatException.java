package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class ZonedDateTimeFormatException extends BaseException {
    ZonedDateTimeFormatException(String errorCode) {
        super(errorCode);
    }
}