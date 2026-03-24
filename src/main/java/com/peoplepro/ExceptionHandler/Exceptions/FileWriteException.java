package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class FileWriteException  extends BaseException {
    FileWriteException(String errorCode){
        super(errorCode);
    }
}
