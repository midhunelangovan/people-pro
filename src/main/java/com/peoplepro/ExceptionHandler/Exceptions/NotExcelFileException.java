package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class NotExcelFileException extends BaseException {
    NotExcelFileException(String errorCode) {
        super(errorCode);
    }
}
