package com.peoplepro.ExceptionHandler;

import com.peoplepro.UtilModel.ErrorResponse;
import lombok.Getter;
import lombok.Setter;
import org.springframework.context.MessageSource;

import java.util.Locale;

@Getter
@Setter
public class BaseException extends RuntimeException {

    private String errorCode;
    private String errorMessage;


    BaseException() {
    }

    protected BaseException(String errorCode, String errorMessage) {
        this.errorCode = errorCode;
        this.errorMessage = errorMessage;
    }

    protected BaseException(String errorCode) {
        this.errorCode = errorCode;
    }

    public ErrorResponse createErrorResponse(MessageSource messageSource) {
        //If message is available for provided code then message will be assigned or else default message will be assigned
        ErrorResponse errorResponse = new ErrorResponse();
        String message = messageSource.getMessage(errorCode, null, errorMessage, Locale.ENGLISH);
        if (message == null) {
            message = "Requested Resource Details Not Found";
        }
        errorResponse.setCode(errorCode);
        errorResponse.setMessage(message);
        return errorResponse;
    }

}
