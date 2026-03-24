package com.peoplepro.ExceptionHandler.Exceptions;

import com.peoplepro.ExceptionHandler.BaseException;

public class ColumnNotFoundException  extends BaseException {
    ColumnNotFoundException(String errorCode){
        super(errorCode);
    }
}
