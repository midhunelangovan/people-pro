package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class DataNotFoundException  extends BaseException {
    DataNotFoundException(String errorCode){
        super(errorCode);
    }
}
