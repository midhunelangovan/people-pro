package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class FileFormatException  extends BaseException {
    FileFormatException(String errorCode){
        super(errorCode);
    }
}
